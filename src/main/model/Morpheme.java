package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public abstract class Morpheme implements Writable {
    protected String word;
    protected String trans; //translation
    protected String def; //definition
    protected boolean prefix; //allows prefix
    protected boolean suffix; //allows suffix
    protected boolean solo; //it can exist on its own
    protected List<Tag> tags;
    protected List<GrammarTag> gramTags;

    // EFFECTS: Constructs a Morpheme (Rootword and Affix extends this)
    public Morpheme(String word, String trans, String def, boolean prefix, boolean suffix, boolean solo) {
        this.word = word;
        this.trans = trans;
        this.def = def;
        this.prefix = prefix;
        this.suffix = suffix;
        this.solo = solo;
        tags = new ArrayList<>();
        gramTags = new ArrayList<>();
    }

    @Override
    public String toString() {
        return word;
    }

    //EFFECTS: getters
    public String getWord() {
        return word;
    }

    public String getTrans() {
        return trans;
    }

    public String getDef() {
        return def;
    }

    public Boolean getPrefix() {
        return prefix;
    }

    public Boolean getSuffix() {
        return suffix;
    }

    public Boolean getSolo() {
        return solo;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public List<GrammarTag> getGramTags() {
        return gramTags;
    }

    //EFFECTS: setters
    public void setWord(String s) {
        EventLog.getInstance().logEvent(new Event("Set word from '" + this.word + "' to '" + s + "'"));
        word = s;
    } 

    public void setTrans(String s) {
        EventLog.getInstance().logEvent(new Event("Set trans from '" + this.trans + "' to '" + s + "'"));
        trans = s;
    }

    public void setDef(String s) {
        EventLog.getInstance().logEvent(new Event("Set def from '" + this.def + "' to '" + s + "'"));
        def = s;
    }

    public void setPrefix(Boolean b) {
        EventLog.getInstance().logEvent(new Event("Set prefix from '" + this.prefix + "' to '" + b + "'"));
        prefix = b;
    }
    
    public void setSuffix(Boolean b) {
        EventLog.getInstance().logEvent(new Event("Set suffix from '" + this.suffix + "' to '" + b + "'"));
        suffix = b;
    }

    // there is no set solo option, solo=true for word, solo=false for affix
    
    // add tags
    public void addTag(Tag t) {
        if (!tags.contains(t)) {
            tags.add(t);
        }
        if (!t.getWords().contains(this)) {
            t.addAssocWord(this);
        }
        EventLog.getInstance()
                    .logEvent(
                        new Event("Tag '" + t.getTagName() + "' added to " 
                            + (solo ? "Word" : "Affix") + " called '" + getWord() + "'"));
    }

    public void addGramTag(GrammarTag g) {
        gramTags.add(g);
        EventLog.getInstance()
                    .logEvent(
                        new Event("GrammarTag '" + g.getTagName() + "' added to " 
                            + (solo ? "Word" : "Affix") + " called '" + getWord() + "'"));
    }

    // remove tags
    public void removeTag(Tag t) {
        tags.remove(t);
        EventLog.getInstance()
                    .logEvent(
                        new Event("Tag '" + t.getTagName() + "' removed from " 
                                + (solo ? "Word" : "Affix") + " called '" + getWord() + "'"));
    }
    
    public void removeGramTag(GrammarTag g) {
        gramTags.remove(g);
        EventLog.getInstance()
                    .logEvent(
                        new Event("GrammarTag '" + g.getTagName() + "' removed from " 
                                + (solo ? "Word" : "Affix") + " called '" + getWord() + "'"));
    }

    //EFFECT: puts the morpheme to json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("word", word);
        json.put("directTrans", trans);
        json.put("def", def);
        json.put("prefix", prefix);
        json.put("suffix", suffix);
        
        JSONArray tagArray = new JSONArray();
        for (Tag t : tags) {
            tagArray.put(t.getTagName());
        }
        json.put("tags", tagArray);

        JSONArray gramArray = new JSONArray();
        for (GrammarTag gt : gramTags) {
            gramArray.put(gt.getTagName());
        }
        json.put("gramTags", gramArray);
        EventLog.getInstance().logEvent(new Event(solo ? "Word '" : "Affix '" + getWord() + "' put to Json"));
        return json;
    }
}
    