package model;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.JsonReader;
import persistence.JsonWriter;
import persistence.Writable;

public class ConlangMaker implements Writable {
    private static final String JSON_STORE = "./data/ConlangMaker.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private String name;

    private List<Word> allWords;
    private List<Affix> allAffixes;
    private List<Tag> allTags;
    private Grammar grammar;
    private ManipulateWord manipulateWord;
    private GrammarRule allGrammarTags;

    private List<GrammarRule> allRules;

    public ConlangMaker() {
        allWords = new ArrayList<>();
        allAffixes = new ArrayList<>();
        allTags = new ArrayList<>();
        grammar = new Grammar();
        manipulateWord = new ManipulateWord();
        allGrammarTags = new GrammarRule();

        allRules = grammar.getRules();
    }

    //getters
    //EFFECTS (x4): getters for allWords, allAffixes, allTags and allRules (grammar.getRules() - for ease of use)
    public List<Word> getAllWords() {
        return allWords;
    }

    public List<Affix> getAllAffixes() {
        return allAffixes;
    }

    public List<Tag> getAllTags() {
        return allTags;
    }

    public List<GrammarRule> getAllRules() {
        return allRules;
    }

    public List<GrammarTag> getAllGramTags() {
        return allGrammarTags.getAllGramTags();
    }

    //adders
    public void addWordToAllWords(Word word) {
        getAllWords().add(word);
        EventLog.getInstance().logEvent(new Event("Added Word '" + word.getWord() + "' to allWords"));
    }

    public void addAffixToAllAffixes(Affix affix) {
        getAllAffixes().add(affix);
        EventLog.getInstance().logEvent(new Event("Added Affix '" + affix.getWord() + "' to allAffixes"));
    }

    //+++ helpers for createWord
    //=================

    //EFFECTS: creates a new Word and adds it to allWords
    //also addTags and addGramTags for it
    public Word createNewWord(List<String> setupWord) {
        Word word = new Word(setupWord.get(0), 
                        setupWord.get(1), 
                        setupWord.get(2), 
                        stringToBoolean(setupWord.get(3)), 
                        stringToBoolean(setupWord.get(4)));
        allWords.add(word);
        //app.addTags(word);
        //app.addGramTags(word);
        EventLog.getInstance().logEvent(new Event("Added Word '" + word.getWord() + "' to allWords"));
        return word;
    }

    //EFFECTS: creates a new Affix and adds it to allAffixes
    //also addTags and addGramTags for it
    public Affix createNewAffix(List<String> setupWord) {
        Affix affix = new Affix(setupWord.get(0), 
                        setupWord.get(1), 
                        setupWord.get(2), 
                        stringToBoolean(setupWord.get(3)), 
                        stringToBoolean(setupWord.get(4)));
        allAffixes.add(affix);
        //app.addTags(affix);
        //app.addGramTags(affix);
        EventLog.getInstance().logEvent(new Event("Added Affix '" + affix.getWord() + "' to allAffixes"));
        return affix;
    }
    
    //EFFECTS: returns true if word from given setupWord is not found 
    //in allWords, false otherwise
    public boolean wordInAllWords(List<String> setupWord) {
        List<String> stringAllWords = new ArrayList<>();
        for (Word word : allWords) {
            stringAllWords.add(word.getWord());
        }

        if (stringAllWords.contains(setupWord.get(0))) {
            return true;
        } else {
            return false;
        }
    }

    //EFFECTS: gets the setupWord from the command
    public List<String> recieveSetupWord(String command) {
        String setupWordString = command.replace("(", "");
        List<String> setupWordList = new ArrayList<>(Arrays.asList(setupWordString
                .split("\\s*" + Pattern.quote(")") + "\\s*")));

        //setupWord = map removeBrackets for all statements
        List<String> setupWord = new ArrayList<>();
        for (String section : setupWordList) {
            setupWord.add(section);
        }
        return setupWord;
    }
    //=================

    //addGramTags helper
    //EFFECTS: returns whether the command can be parsed or not (true or false)
    public boolean verifyCommandCanParse(String command, List<GrammarTag> gramTags) {
        return (isInteger(command) 
                && Integer.parseInt(command) > 0 
                && Integer.parseInt(command) <= gramTags.size());
    }

    //===============
    
    //createRule

    //EFFECTS: eventLogs createRules
    public void eventLogClearRule() {
        EventLog.getInstance().logEvent(new Event("Rule cleared"));
    }

    //MODIFIES: allRules
    //EFFECTS: adds the rule to all rules
    public boolean addRuleToAllRules(GrammarRule rule) {
        if (!rule.getRule().isEmpty()) {
            grammar.addRule(rule);
            EventLog.getInstance().logEvent(new Event("Added Rule '" + rule.toString() + "' to allRules"));
            return true;
        }
        EventLog.getInstance().logEvent(new Event("Empty Rule not added to allRules"));
        return false;
    }


    //directTranslate

    //EFFECTS: translates the engText to conlang Text
    //note: copied from ConlangMakerUI
    public String engToConlang(String engText) {
        List<String> listOfEnglishWords = new ArrayList<>(Arrays.asList(engText.split("\\s+")));
        List<String> finalResult = new ArrayList<>();

        for (String stringEng : listOfEnglishWords) {
            Word found = null;

            for (Word word : getAllWords()) {
                if (word.getTrans().equals(stringEng)) {
                    found = word;
                    finalResult.add(found.getWord());
                    break;
                }
            }

            if (found == null) {
                finalResult.add("<NONE>");
            }
        }
        EventLog.getInstance().logEvent(new Event("English '" + engText + "' translated to '" + finalResult + "'"));
        return String.join(" ", finalResult);
    }

    //EFFECTS: translates conlang text to eng text
    //note: copied from ConlangMakerUI
    public String conlangToEng(String conlangText) {
        List<String> listOfConlangWords = new ArrayList<>(Arrays.asList(conlangText.split("\\s+")));
        List<String> finalResult = new ArrayList<>();

        for (String stringCon : listOfConlangWords) {
            Word found = null;

            for (Word word : getAllWords()) {
                if (word.getWord().equals(stringCon)) {
                    found = word;
                    finalResult.add(found.getTrans());
                    break;
                }
            }

            if (found == null) {
                finalResult.add("<NONE>");
            }
        }
        EventLog.getInstance().logEvent(new Event("Conlang '" + conlangText + "' translated to '" + finalResult + "'"));
        return String.join(" ", finalResult);
    }

    //============

    //searchByTag

    //EFFECTS: returns a list of all tag names
    public List<String> getAllTagNameList() {
        List<String> list = new ArrayList<>();
        for (Tag tag : allTags) {
            list.add(tag.getTagName());
        }
        return list;
    }

    //REQUIRES: the tag exists
    //MODIFIES: wordList, affixList
    //EFFECTS: searches allWords and allAffixes with words and affixes with the tag,
    // and adds them to wordList and affixList by their tagName respectively
    public void searchWordsAndAffixes(Tag tag, List<String> wordList, List<String> affixList) {
        for (Word word : allWords) {
            if (word.getTags().contains(tag)) {
                wordList.add(word.getWord());
            }
        }

        for (Affix affix : allAffixes) {
            if (affix.getTags().contains(tag)) {
                affixList.add(affix.getWord());
            }
        }

        if (tag != null) {
            EventLog.getInstance().logEvent(
                new Event("Searched by the tag '" + tag.getTagName() 
                    + "', words: " + wordList.toString() + ", affixes: " + affixList.toString()));
        } else {
            EventLog.getInstance().logEvent(
                new Event("Tried to search by null tag, failed"));
        }
    }

    //==============

    //get Specs

    //EFFECTS: eventLogs getSpecs
    public void eventLogGetSpecs(String type, String name, String type2) {
        if (type.equals("word") || type.equals("affix") || type.equals("tag")) {
            EventLog.getInstance().logEvent(new Event("Got specs for " + type + " '" + name + "'"));
        } else {
            EventLog.getInstance().logEvent(new Event("Unable to get specs for " + type2 + " that does not exist"));
        }   
    }

    //==============

    //delete

    //EFFECTS: eventlog for delete
    public void eventLogDelete(String type, String name) {
        if (type.equals("word") || type.equals("affix") || type.equals("tag") || type.equals("rule")) {
            EventLog.getInstance().logEvent(new Event("Deleted the " + type + " '" + name + "'"));
        } else {
            EventLog.getInstance().logEvent(new Event("Unable to delete '" + name + "'"));
        }
    }

    //==============

    //combineWords

    //EFFECTS: clears createdWords and selectedWords lists in Manipulate Word
    public void clearManipulateWordLists() {
        manipulateWord.clearLists();
    }

    //EFFECTS: checks validity in combineWOrds
    public boolean checkValidityCombineWords(Word root) {
        if (root == null) {
            return false;
        }
        return true;
    }

    //EFFECTS: makes combined words from root and morpheme, 
    // remove the word from combinedWords if it already exists in allWords
    // also remove duplicate combined words
    public List<Word> processCombinedWords(Word root, Morpheme morpheme) {
        manipulateWord.clearLists();
        manipulateWord.combine(root, morpheme);
        List<Word> createdWords = manipulateWord.getCreatedWords();

        //removes createdWords that already exists in allWords
        for (int i = 0; i < createdWords.size(); i++) {
            if (getListStringFromListWord(allWords).contains(createdWords.get(i).toString())) {
                createdWords.remove(i);
                i--;
            }
        }

        //remove duplicates
        if (createdWords.size() > 1
                && createdWords.get(0).getWord()
                .equals(createdWords.get(1).getWord())) {
            createdWords.remove(0);
        }

        EventLog.getInstance().logEvent(
            new Event("CreatedWords processed to remove duplicates and words that already exist"));
        return createdWords;
    }

    //EFFECTS: gets the createdWords
    public List<Word> getCreatedWords() {
        return manipulateWord.getCreatedWords();
    }

    //EFFECTS: selects the Word with the new inputs and all
    public Word getSelectedWord(Word word, String transInput, String defInput,
                                    boolean prefixInput, boolean suffixInput) {
        return manipulateWord.select(word, transInput, defInput, prefixInput, suffixInput);
    }

    //EFFECTS: returns list of selectedWords
    public List<Word> getSelectedWords() {
        return manipulateWord.getSelectedWords();
    }


    //===================

    //check grammar

    //EFFECTS: converts stringSentence to wordSentence, if cannot, sentenceIsValid
    // is false, and this method returns false (which breaks the loop)
    public boolean addWordsToSentence(List<String> stringSentence, List<Word> sentence, boolean sentenceIsValid) {
        for (String stringWord : stringSentence) {
            if (getWordFromString(stringWord) != null) {
                sentence.add(getWordFromString(stringWord));
            } else {
                sentenceIsValid = false;
                return sentenceIsValid;
            }
        }
        
        return sentenceIsValid;
    }

    //EFFECTS: checks the rules for the List<Word> sentence
    public boolean checkRules(List<Word> sentence) {
        return grammar.checkRules(sentence);
    }

    //====================
    //EFFECTS: puts the keys of name, allWords, allAffixes, allTags, allRules
    // to json
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("allWords", listToJson(allWords));
        json.put("allAffixes", listToJson(allAffixes));
        json.put("allTags", listToJson(allTags));
        json.put("allRules", listToJson(allRules));
        return json;
    }
    
    //EFFECTS: returns all words in ConlangMaker as a JSON array
    private JSONArray listToJson(List<? extends Writable> list) {
        JSONArray jsonArray = new JSONArray();

        for (Writable object : list) {
            jsonArray.put(object.toJson());
        }

        return jsonArray;
    } 

    //MODIFIES: this
    //EFFECTS: saves the conlangMaker to file
    public boolean saveConlangMaker(String filename) {
        try {
            JsonWriter writer = new JsonWriter(filename);
            writer.open();
            writer.write(this);
            writer.close();
            EventLog.getInstance().logEvent(new Event("Saved Conlang named '" + filename + "'"));
            return true;
        } catch (FileNotFoundException e) {
            EventLog.getInstance().logEvent(new Event("Unable to save Conlang named '" + filename + "'"));
            return false;
        }
    }

    //MODIFIES: this
    // EFFECTS: loads conlangMaker from file
    public boolean loadConlangMaker(String filename) {
        try {
            JsonReader reader = new JsonReader(filename);
            ConlangMaker loaded = reader.read();

            // copy fields
            this.allWords.clear();
            this.allWords.addAll(loaded.allWords);

            this.allAffixes.clear();
            this.allAffixes.addAll(loaded.allAffixes);

            this.allTags.clear();
            this.allTags.addAll(loaded.allTags);

            this.allRules.clear();
            this.allRules.addAll(loaded.allRules);

            EventLog.getInstance().logEvent(new Event("Loaded Conlang named '" + filename + "'"));
            return true;
        } catch (IOException e) {
            EventLog.getInstance().logEvent(new Event("Unable to load Conlang named '" + filename + "'"));
            return false;
        }
    }

       //$$$ miscellaneous helpers
    //====================
    
    //REQUIRES: tag with tagName specified exists in allTags
    //EFFECTS: helper for addTags, get the Tag based on the string with the tag name
    public Tag getTagFromString(String tagName) {
        for (Tag tag : allTags) {
            if (tag.getTagName().equals(tagName)) {
                return tag;
            }
        }
        return null;
    }

    //EFFECTS: gets list of tagnames from list of tags
    public List<String> getListOfTagNames(List<Tag> tagList) {
        List<String> stringTagList = new ArrayList<>();
        for (Tag tag : tagList) {
            stringTagList.add(tag.getTagName());
        }
        return stringTagList;
    }

    //EFFECTS: gets all tagNames from tagList and put them in a long string
    public String getStringFromListOfTags(List<Tag> tagList) {
        List<String> stringTagList = new ArrayList<>();
        for (Tag tag : tagList) {
            stringTagList.add(tag.getTagName());
        }
        String result = String.join(", ", stringTagList);
        return "[" + result + "]";
    }

    //EFFECTS: gets all gramTagNames from tagList and put them in a long string
    public String getStringFromListOfGramTags(List<GrammarTag> tagList) {
        List<String> stringTagList = new ArrayList<>();
        for (GrammarTag tag : tagList) {
            stringTagList.add(tag.getTagName());
        }
        String result = String.join(", ", stringTagList);
        return "[" + result + "]";
    }

    //EFFECTS: gets all words from wordList and put them in a long string
    public String getStringFromListOfWord(List<Word> wordList) {
        List<String> stringWordList = new ArrayList<>();
        for (Word word : wordList) {
            stringWordList.add(word.getWord());
        }
        String result = String.join(", ", stringWordList);
        return "[" + result + "]";
    }

    //EFFECTS: gets all words from wordList and put them in a long string
    public String getStringFromListOfMorpheme(List<Morpheme> morphemeList) {
        List<String> stringWordList = new ArrayList<>();
        for (Morpheme morpheme : morphemeList) {
            stringWordList.add(morpheme.getWord());
        }
        String result = String.join(", ", stringWordList);
        return "[" + result + "]";
    }

    //EFFECTS: gets list of string words from list of words
    public List<String> getListStringFromListWord(List<Word> wordList) {
        List<String> stringWordList = new ArrayList<>();
        for (Word word : wordList) {
            stringWordList.add(word.toString());
        }
        return stringWordList;
    }

    //EFFECTS: gets list of string affixes from list of affixes
    public List<String> getListStringFromListAffixes(List<Affix> wordList) {
        List<String> stringWordList = new ArrayList<>();
        for (Affix word : wordList) {
            stringWordList.add(word.toString());
        }
        return stringWordList;
    }

    //EFFECTS: gets list of string rules from list of rules
    public List<String> getListStringFromListRules(List<GrammarRule> ruleList) {
        List<String> list = new ArrayList<>();
        for (GrammarRule rule : ruleList) {
            list.add(rule.toString());
        }
        return list;
    }

    //REQUIRES: word with string word specified exists in allWords
    //EFFECTS: helper for a many of the methods below to get Word based on the string word.
    public Word getWordFromString(String wordName) {
        for (Word word : allWords) {
            if (word.getWord().equals(wordName)) {
                return word;
            }
        }
        return null;
    }  

    //REQUIRES: affix with string affix specified exists in allAffixes
    //EFFECTS: gets the Affix based on the string affix.
    public Affix getAffixFromString(String affixName) {
        for (Affix affix : allAffixes) {
            if (affix.getWord().equals(affixName)) {
                return affix;
            }
        }
        return null;
    }

    //REQUIRES: morpheme with string morpheme specified exists 
    // in allWords and allAffixes
    //EFFECTS: gets the Morpheme based on the string morpheme
    public Morpheme getMorphemeFromString(String morphemeName) {
        List<Morpheme> allMorphemes = new ArrayList<>();
        allMorphemes.addAll(allWords);
        allMorphemes.addAll(allAffixes);
        //https://www.baeldung.com/java-combine-collections

        for (Morpheme m : allMorphemes) {
            if (m.getWord().equals(morphemeName)) {
                return m;
            }
        }
        return null;
    }

    //REQUIRES: rule with string rule specified exists 
    // in allRules (crashing out rn)
    //EFFECTS: gets the GrammarRule based on the string grammarRule
    public GrammarRule getRuleFromString(String ruleString) {
        for (GrammarRule rule : grammar.getRules()) {
            if (rule.toString().equals(ruleString)) {
                return rule;
            }
        }
        return null;
    }

    //EFFECTS: converts a string true/false t/f to boolean
    //!!! add any capitalization variation
    public boolean stringToBoolean(String statement) {
        if (statement.equals("true") || statement.equals("t")) {
            return true;
        } else if (statement.equals("false") || statement.equals("f")) {
            return false;
        } else {
            return true; //Default true ig (it's easier for the user I swear)
        }
    }

    //EFFECTS: true if string can be converted to integer, false otherwise
    public boolean isInteger(String str) {
        if (str == null) {
            return false;
        }
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    //EFFECTS: gets list of words from string
    public List<Word> getListOfWordFromString(String str) {
        List<Word> wordlist = new ArrayList<>();
        String[] list = str.trim().split("\\s+");
        for (String name : list) {
            if (getWordFromString(name) != null) {
                wordlist.add(getWordFromString(name));
            } else {
                return null;
            }
        }
        return wordlist;
    }

    //====================
}
