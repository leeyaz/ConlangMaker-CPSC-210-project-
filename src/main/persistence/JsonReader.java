package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Affix;
import model.GrammarRule;
import model.GrammarTag;
import model.Morpheme;
import model.Tag;
import model.Word;
import model.ConlangMaker;

//alot of code from JsonSerializationDemo and modified to work with what i have
// Represents a reader that reads ConlangMaker from JSON data stored in file
public class JsonReader { 
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public ConlangMaker read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseConlangMaker(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses workroom from JSON object and returns it
    private ConlangMaker parseConlangMaker(JSONObject jsonObject) {
        ConlangMaker cm = new ConlangMaker();
        addAllTags(cm, jsonObject);

        //reliant on Tag, GrammarTag
        addAllWords(cm, jsonObject);
        addAllAffixes(cm, jsonObject);

        //reliant on GrammarTag
        addAllRules(cm, jsonObject);

        return cm;
    }

    // MODIFIES: cm
    // EFFECTS: parses allTags from JSON object and adds them to conlang maker
    private void addAllTags(ConlangMaker cm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("allTags");
        for (Object json : jsonArray) {
            JSONObject nextTag = (JSONObject) json;
            addTag(cm, nextTag);
        }
    }

    // MODIFIES: cm
    // EFFECTS: parses tag from JSON object and adds it to conlang maker
    private void addTag(ConlangMaker cm, JSONObject jsonObject) {
        String tagName = jsonObject.getString("tagName");
        String tagDef = jsonObject.getString("tagDef");
        
        Tag tag = new Tag(tagName, tagDef);

        cm.getAllTags().add(tag);
    }


    // MODIFIES: cm
    // EFFECTS: parses allWords from JSON object and adds them to conlang maker
    private void addAllWords(ConlangMaker cm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("allWords");
        for (Object json : jsonArray) {
            JSONObject nextWord = (JSONObject) json;
            addWord(cm, nextWord);
        }
    }

    // MODIFIES: cm
    // EFFECTS: parses word from JSON object and adds it to conlang maker
    private void addWord(ConlangMaker cm, JSONObject jsonObject) {
        String wordName = jsonObject.getString("word");
        String directTrans = jsonObject.getString("directTrans");
        String def = jsonObject.getString("def");
        boolean prefix = jsonObject.getBoolean("prefix");
        boolean suffix = jsonObject.getBoolean("suffix");
        
        Word word = new Word(wordName, directTrans, def, prefix, suffix);

        //load tags
        JSONArray tagsArray = jsonObject.getJSONArray("tags");
        addTagsToMorpheme(cm, word, tagsArray);

        //load grammarTags
        JSONArray gramTagsArray = jsonObject.getJSONArray("gramTags");
        addGramTagsToMorpheme(cm, word, gramTagsArray);

        cm.getAllWords().add(word);
    }

    // MODIFIES: cm
    // EFFECTS: parses allWords from JSON object and adds them to conlang maker
    private void addAllAffixes(ConlangMaker cm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("allAffixes");
        for (Object json : jsonArray) {
            JSONObject nextAffix = (JSONObject) json;
            addAffix(cm, nextAffix);
        }
    }

    // MODIFIES: cm
    // EFFECTS: parses word from JSON object and adds it to conlang maker
    private void addAffix(ConlangMaker cm, JSONObject jsonObject) {
        String wordName = jsonObject.getString("word");
        String directTrans = jsonObject.getString("directTrans");
        String def = jsonObject.getString("def");
        boolean prefix = jsonObject.getBoolean("prefix");
        boolean suffix = jsonObject.getBoolean("suffix");
        
        Affix affix = new Affix(wordName, directTrans, def, prefix, suffix);

        //load tags
        JSONArray tagsArray = jsonObject.getJSONArray("tags");
        addTagsToMorpheme(cm, affix, tagsArray);

        //load grammarTags
        JSONArray gramTagsArray = jsonObject.getJSONArray("gramTags");
        addGramTagsToMorpheme(cm, affix, gramTagsArray);

        cm.getAllAffixes().add(affix);
    }

    // MODIFIES: cm
    // EFFECTS: parses grammarRule from JSON object and adds it to conlang maker
    private void addAllRules(ConlangMaker cm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("allRules");
        for (Object json : jsonArray) {
            JSONObject nextRule = (JSONObject) json;
            addRule(cm, nextRule);
        }
    }

    // MODIFIES: cm
    // EFFECTS: parses word from JSON object and adds it to conlang maker
    private void addRule(ConlangMaker cm, JSONObject jsonObject) {
        JSONArray ruleArray = jsonObject.getJSONArray("rule");
        GrammarRule rule = new GrammarRule();

        for (int i = 0; i < ruleArray.length(); i++) {
            String tagName = ruleArray.getString(i);
            GrammarTag gramTag = rule.getGramTagFromString(tagName); // lookup in static list
            rule.getRule().add(gramTag);
        }

        cm.getAllRules().add(rule);
    }

    //HELPERS BELOW FOR addWord and addAffix: vvvvvv

    //MODIFIES: word
    //EFFECTS: adds tags to the word
    private void addTagsToMorpheme(ConlangMaker cm, Morpheme word, JSONArray tagsArray) {
        for (Object obj : tagsArray) {
            String tagName = (String) obj;
            Tag tag = findTagByName(cm, tagName);

            if (tag != null) {
                word.addTag(tag);
            }
        }
    }

    //MODIFIES: word
    //EFFECTS: adds gramTags to the word
    private void addGramTagsToMorpheme(ConlangMaker cm, Morpheme word, JSONArray gramTagsArray) {
        GrammarRule allGramTags = new GrammarRule();
        for (Object obj : gramTagsArray) {
            String gramTagName = (String) obj;
            GrammarTag gt = allGramTags.getGramTagFromString(gramTagName);

            if (gt != null) {
                word.addGramTag(gt);
            }
        }
    }

    //EFFECTS: gets the Tag from the String name
    private Tag findTagByName(ConlangMaker cm, String name) {
        for (Tag tag : cm.getAllTags()) {
            if (tag.getTagName().equals(name)) {
                return tag;
            }
        }
        return null;
    }
}
