package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestGrammarRule {
    GrammarRule rule;

    @BeforeEach
    void runBefore() {
        rule = new GrammarRule();
    }

    @Test
    void testConstructor() {
        assertTrue(rule.getRule().isEmpty());
        assertFalse(rule.getAllGramTags().isEmpty());
    }

    @Test
    void addAndRemoveGramTags() {
        GrammarTag noun = rule.getAllGramTags().get(0);
        rule.getRule().add(noun);

        assertFalse(rule.getRule().isEmpty());
        assertEquals(1, rule.getRule().size());
        assertEquals(noun, rule.getRule().get(0));
    }

    @Test
    void testGetRuleAsListOfStrings() {
        GrammarTag noun = new GrammarTag("noun", "");

        rule.getRule().add(noun);

        List<String> list = rule.getRuleAsListOfStrings();

        assertEquals("noun", list.get(0));
    }

    @Test
    void testGetGramTagFromString() {
        GrammarTag result = rule.getGramTagFromString("noun");

        assertEquals("noun", result.getTagName());
    }

    @Test
    void testGetGramTagFromStringNotFound() {
        GrammarTag result = rule.getGramTagFromString("not a grammar tag");

        assertEquals(null, result);
    }

    @Test
    void testGetGramTagsAsListOfString() {
        List<String> list = rule.getGramTagsAsListOfString();

        assertTrue(list.contains("noun"));
    }

    @Test
    void testToString() {
        GrammarTag noun = new GrammarTag("noun", "");
        GrammarTag verb = new GrammarTag("verb", "");

        rule.getRule().add(noun);
        rule.getRule().add(verb);

        assertEquals("[noun verb]", rule.toString());
    }
}
