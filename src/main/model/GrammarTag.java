package model;

import java.util.List;

// grammar tags are a requirement along with normal tags.
// each grammar tag is associated with an enum of the same name?
// this is how the GrammarChecker will see if the words are in the right order or not.
public class GrammarTag extends Tag {
    String tagName;
    String tagDef;

    public GrammarTag(String tagName, String tagDef) {
        super(tagName, tagDef);
    }
    //might delete this and replace this with Tag in the future
    
    //!!!! REDO WITH literal EQUALS
    /* 
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GrammarTag)) return false;
        GrammarTag other = (GrammarTag) o;
        return getTagName().equals(other.getTagName());
    }

    @Override
    public int hashCode() {
        return getTagName().hashCode();
    }
        */

}
