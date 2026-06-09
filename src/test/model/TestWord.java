package model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestWord {
    private Morpheme word1;

    @BeforeEach
    void runBefore() {
        word1 = new Word("ellpa", "apple", "it's a famous fruit", true, false);
    }

    @Test
    void testConstructor() {
        assertEquals("ellpa", word1.getWord());
        assertEquals("apple", word1.getTrans());
        assertEquals("it's a famous fruit", word1.getDef());
        assertTrue(word1.getPrefix());
        assertFalse(word1.getSuffix());
        assertTrue(word1.getSolo());
        assertTrue(word1.getTags().isEmpty());
        assertTrue(word1.getGramTags().isEmpty());
    }

    @Test
    void testSetters() {
        word1.setWord("egnaro");
        word1.setTrans("orange");
        word1.setDef("it's an orange fruit");
        word1.setPrefix(false);
        word1.setSuffix(true);

        assertEquals("egnaro", word1.getWord());
        assertEquals("orange", word1.getTrans());
        assertEquals("it's an orange fruit", word1.getDef());
        assertFalse(word1.getPrefix());
        assertTrue(word1.getSuffix());
        assertTrue(word1.getSolo());
    }

    @Test
    void testTagAddAndRemove() {
        assertTrue(word1.getTags().isEmpty());
        assertTrue(word1.getGramTags().isEmpty());

        Tag fruit = new Tag("fruit", "yummy things that grow from trees");
        Tag food = new Tag("food", "edible");

        word1.addTag(fruit);
        assertEquals(1, word1.getTags().size());
        assertEquals(fruit, word1.getTags().get(0));

        word1.addTag(food);
        assertEquals(2, word1.getTags().size());
        assertEquals(fruit, word1.getTags().get(0));
        assertEquals(food, word1.getTags().get(1));

        GrammarTag noun = new GrammarTag("noun", "its a thing");
        word1.addGramTag(noun);
        assertEquals(1, word1.getGramTags().size());
        assertEquals(noun, word1.getGramTags().get(0));

        word1.removeTag(fruit);
        assertEquals(1, word1.getTags().size());
        assertEquals(food, word1.getTags().get(0));

        word1.removeGramTag(noun);
        assertTrue(word1.getGramTags().isEmpty());

        //it kinda just occured to me how pointless it is to write tests for this
    }
    
}
