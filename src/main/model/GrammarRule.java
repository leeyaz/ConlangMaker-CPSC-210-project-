package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class GrammarRule implements Writable {
    protected List<GrammarTag> rule;
    protected static final List<GrammarTag> gramTags = new ArrayList<>(
            Arrays.asList(
                new GrammarTag("noun", ""),
                new GrammarTag("pronoun", ""),
                new GrammarTag("propernoun", ""),
                new GrammarTag("adjective", ""),
                new GrammarTag("preposition", ""),
                new GrammarTag("verb", ""),
                new GrammarTag("adverb", ""),
                new GrammarTag("conjunction", ""),
                new GrammarTag("interjection", ""),
                new GrammarTag("determiner", ""),
                new GrammarTag("interrogative", ""),
                new GrammarTag("location", "")));
                //https://www.codejava.net/java-core/collections/initialize-list-with-values
                //mutable list if want to add more
                
    //constructor
    public GrammarRule() {
        rule = new ArrayList<>();
    }

    //EFFECTS: getGramTags
    public List<GrammarTag> getAllGramTags() {
        return gramTags;
    }

    //EFFECTS: returns the rule
    public List<GrammarTag> getRule() {
        return rule;
    }

    //EFFECTS: clears a rule
    public void clearRule() {
        EventLog.getInstance().logEvent(new Event("Rule '" + rule.toString() + "' is cleared to []"));
        rule.clear();
    }

    //EFFECTS: adds gramTag to rule
    public void addGramTagToRule(GrammarTag gramTag) {
        EventLog.getInstance().logEvent(
            new Event("GrammarTag '" + gramTag.toString() + "' added to Rule '" + rule.toString() + "'"));
        rule.add(gramTag);
    }

    //EFFECTS: gets gramTags as a List of Sting
    public List<String> getGramTagsAsListOfString() {
        List<String> list = new ArrayList<>();
        for (GrammarTag gramTag : gramTags) {
            list.add(gramTag.getTagName());
        }
        return list;
    }

    //EFFECTS: gets rule as a list of Strings of tagName of each gramTag
    public List<String> getRuleAsListOfStrings() {
        List<String> list = new ArrayList<>();
        for (GrammarTag gramTag : rule) {
            list.add(gramTag.getTagName());
        }
        return list;
    }

    //EFFECTS: get gramTag based on String
    public GrammarTag getGramTagFromString(String name) {
        for (GrammarTag gramTag : gramTags) {
            if (gramTag.getTagName().equals(name)) {
                return gramTag;
            }
        }
        return null;
    }

    //EFFECTS: puts the rule to json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray tagsArray = new JSONArray();
        
        for (GrammarTag gramTag : this.rule) {
            tagsArray.put(gramTag.getTagName());
        }

        json.put("rule", tagsArray);
        EventLog.getInstance().logEvent(new Event("Rule '" + rule.toString() + "' put to Json"));
        return json;
    }

    //EFFECTS: returns the rule as a string
    //MODIFIES: this
    @Override
    public String toString() {
        List<String> stringRuleList = new ArrayList<>();
        for (GrammarTag gramTag : rule) {
            stringRuleList.add(gramTag.getTagName());
        }
        return "[" + String.join(" ", stringRuleList) + "]";
    }
    
}