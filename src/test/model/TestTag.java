package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestTag {
    private Tag tag;

    @BeforeEach
    void runBefore() {
        tag = new Tag("thing", "idk");
    }

    @Test
    void testConstructor() {
        assertEquals("thing", tag.getTagName());
        assertEquals("idk", tag.getTagDef());
        assertTrue(tag.getWords().isEmpty());
    }

    @Test
    void testSetters() {
        tag.setTagName("new name");
        tag.setTagDef("new def");

        Word thing = new Word("thing", "thing", "idk here", true, true);
        Affix er  = new Affix("er", "in", "within", true, false);
        tag.setAssocWords(List.of(
                thing,
                er));
        
        assertEquals("new name", tag.getTagName());
        assertEquals("new def", tag.getTagDef());
        assertFalse(tag.getWords().isEmpty());
        assertEquals(2, tag.getWords().size());
        assertEquals(thing, tag.getWords().get(0));
        assertEquals(er, tag.getWords().get(1));
    }

    @Test 
    void addRemoveAssocWord() {
        Word thing = new Word("thing", "thing", "idk here", true, true);

        tag.addAssocWord(thing);
        assertFalse(tag.getWords().isEmpty());
        assertEquals(1, tag.getWords().size());
        assertEquals(thing, tag.getWords().get(0));

        tag.removeAssocWord(thing);
        assertTrue(tag.getWords().isEmpty());
        assertEquals(0, tag.getWords().size());
    }
}
