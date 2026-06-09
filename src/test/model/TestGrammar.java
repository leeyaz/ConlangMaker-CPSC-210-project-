package model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestGrammar {
    Grammar grammar;
    GrammarRule rule1;

    @BeforeEach
    void runBefore() {
        grammar = new Grammar();
        rule1 = new GrammarRule();
    }

    @Test
    void testConstructor() {
        assertTrue(grammar.getRules().isEmpty());
    }

    @Test
    void testAddAndRemoveRules() {
        rule1.getRule().add(rule1.getAllGramTags().get(0));
        grammar.addRule(rule1);
        assertTrue("noun" == grammar.getRules().get(0).getRule().get(0).getTagName());
        grammar.removeRule(rule1);
        assertTrue(grammar.getRules().isEmpty());
    }

    @Test
    void testCheckRules() {
        rule1.getRule().add(rule1.getAllGramTags().get(0));
        rule1.getRule().add(rule1.getAllGramTags().get(5));
        grammar.addRule(rule1);
        assertTrue("noun" == grammar.getRules().get(0).getRule().get(0).getTagName());
        assertTrue("verb" == grammar.getRules().get(0).getRule().get(1).getTagName());
        
        Word word = new Word("thing", "rah", "idk something", false, false);
        word.addGramTag(rule1.getAllGramTags().get(0));
        word.addGramTag(rule1.getAllGramTags().get(5));
        
        List<Word> sentence = new ArrayList<>(Arrays.asList(word, word));
        List<Word> wontWork = new ArrayList<>(Arrays.asList(word));
        List<Word> wontWork1 = new ArrayList<>(Arrays.asList(word, word, word));

        assertTrue(grammar.checkRules(sentence));
        assertFalse(grammar.checkRules(wontWork));
        assertFalse(grammar.checkRules(wontWork1));
    }
}