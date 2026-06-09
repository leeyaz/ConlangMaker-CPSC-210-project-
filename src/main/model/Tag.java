package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

import java.util.ArrayList;

public class Tag implements Writable {
    private String tagName;
    private String tagDef;
    private List<Morpheme> assocWords;

    //EFFECTS: constructs a tag
    public Tag(String tagName, String tagDef) {
        this.tagName = tagName;
        this.tagDef = tagDef;
        assocWords = new ArrayList<>();
    }

    @Override
    public String toString() {
        return tagName;
    }

    //EFFECTS: getters
    public String getTagName() {
        return tagName;
    }

    public String getTagDef() {
        return tagDef;
    }

    public List<Morpheme> getWords() {
        return assocWords;
    }

    //EFFECTS: setters
    public void setTagName(String s) {
        tagName = s;
    }

    public void setTagDef(String d) {
        tagDef = d;
    }

    public void setAssocWords(List<Morpheme> l) {
        assocWords = l;
    }

    //EFFECTS: adds assocWord
    public void addAssocWord(Morpheme w) {
        assocWords.add(w);
        EventLog.getInstance()
                    .logEvent(
                        new Event("Associated " + (w.getSolo() ? "word" : "affix") 
                            + " called '" + w.getWord() + "' added to tag called '" 
                            + this.tagName + "'"));
    }

    //EFFECTS: removes assocWord
    public void removeAssocWord(Morpheme w) {
        assocWords.remove(w);
        EventLog.getInstance()
                    .logEvent(
                        new Event("Associated " + (w.getSolo() ? "word" : "affix") 
                            + " called '" + w.getWord() + "' removed from tag called '" 
                            + this.tagName + "'"));
    }

    //EFFECTS: puts tag to json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("tagName", tagName);
        json.put("tagDef", tagDef);
        
        JSONArray wordsArray = new JSONArray();
        for (Morpheme m : getWords()) {
            wordsArray.put(m.getWord());
        }

        EventLog.getInstance().logEvent(new Event("Tag '" + getTagName() + "' put to Json"));
        return json;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((tagName == null) ? 0 : tagName.hashCode());
        return result;
    }

    /* 
    //do i even need this
    //EFFECTS: returns tag specifications as String
    public String stringTag() {
        List<String> assocWordStrings = new ArrayList<>();

        for (Morpheme word : assocWords) {
            assocWordStrings.add(word.getWord());
        }

        return String.join("\n",
            "tagName: ".concat(tagName),
            "tagDef: ".concat(tagDef),
            "associated words: ".concat(String.join(", ", assocWordStrings)));
            //https://www.w3schools.com/java/ref_string_join.asp
            //https://dzone.com/articles/java-8-convert-list-to-string-comma-separated
    }
    */
    
    
}
