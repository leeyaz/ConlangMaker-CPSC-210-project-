package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class TestConlangMaker {

    private ConlangMaker cm;

    @BeforeEach
    void runBefore() {
        cm = new ConlangMaker();
    }

    @Test
    void testCreateNewWord() {
        List<String> setupWord = Arrays.asList("cat", "kat", "animal", "true", "false");

        Word w = cm.createNewWord(setupWord);

        assertEquals(1, cm.getAllWords().size());
        assertEquals("cat", w.getWord());
    }

    @Test
    void testCreateNewAffix() {
        List<String> setupWord = Arrays.asList("pre", "pre", "before", "true", "false");

        Affix a = cm.createNewAffix(setupWord);

        assertEquals(1, cm.getAllAffixes().size());
        assertEquals("pre", a.getWord());
    }

    @Test
    void testWordInAllWords() {
        List<String> setupWord = Arrays.asList("dog", "dog", "animal", "true", "false");
        cm.createNewWord(setupWord);

        assertTrue(cm.wordInAllWords(setupWord));

        List<String> other = Arrays.asList("cat", "cat", "animal", "true", "false");
        assertFalse(cm.wordInAllWords(other));
    }

    @Test
    void testRecieveSetupWord() {
        List<String> result = cm.recieveSetupWord("(a)(b)(c)");

        assertEquals(3, result.size());
        assertEquals("a", result.get(0));
        assertEquals("b", result.get(1));
        assertEquals("c", result.get(2));
    }

    @Test
    void testVerifyCommandCanParse() {
        List<GrammarTag> tags = new ArrayList<>();
        tags.add(new GrammarTag("noun", ""));
        tags.add(new GrammarTag("verb", ""));

        assertTrue(cm.verifyCommandCanParse("1", tags));
        assertFalse(cm.verifyCommandCanParse("0", tags));
        assertFalse(cm.verifyCommandCanParse("3", tags));
        assertFalse(cm.verifyCommandCanParse("abc", tags));
    }

    @Test
    void testAddRuleToAllRules() {
        GrammarRule rule = new GrammarRule();
        rule.getRule().add(new GrammarTag("noun", ""));

        assertTrue(cm.addRuleToAllRules(rule));
        assertEquals("noun", cm.getAllRules().get(0).getRule().get(0).getTagName());

        GrammarRule empty = new GrammarRule();
        assertFalse(cm.addRuleToAllRules(empty));
    }

    @Test
    void testGetAllTagNameList() {
        Tag t1 = new Tag("egg", "dunc's little bro");
        Tag t2 = new Tag("dunc", "egg's big bro");

        cm.getAllTags().add(t1);
        cm.getAllTags().add(t2);

        List<String> result = cm.getAllTagNameList();

        assertEquals(2, result.size());
        assertTrue(result.contains("egg"));
        assertTrue(result.contains("dunc"));
    }

    @Test
    void testCheckValidityCombineWords() {
        assertFalse(cm.checkValidityCombineWords(null));

        Word w = new Word("dog","dog","animal",true,false);
        assertTrue(cm.checkValidityCombineWords(w));
    }

    @Test
    void testAddWordsToSentence() {
        Word w = new Word("dog","dog","animal",true,false);
        cm.getAllWords().add(w);

        List<String> input = Arrays.asList("dog");
        List<Word> sentence = new ArrayList<>();

        boolean result = cm.addWordsToSentence(input, sentence, true);

        assertTrue(result);
        assertEquals(1, sentence.size());

        List<String> bad = Arrays.asList("unknown");
        sentence.clear();

        boolean result2 = cm.addWordsToSentence(bad, sentence, true);

        assertFalse(result2);
    }

    @Test
    void testStringToBoolean() {
        assertTrue(cm.stringToBoolean("true"));
        assertTrue(cm.stringToBoolean("t"));
        assertFalse(cm.stringToBoolean("false"));
        assertFalse(cm.stringToBoolean("f"));

        // should default to true
        assertTrue(cm.stringToBoolean("random"));
    }

    @Test
    void testIsInteger() {
        assertTrue(cm.isInteger("5"));
        assertFalse(cm.isInteger("abc"));
        assertFalse(cm.isInteger(null));
    }

    @Test
    void testGetWordFromString() {
        Word w = new Word("dog","dog","animal",true,false);
        cm.getAllWords().add(w);

        assertEquals(w, cm.getWordFromString("dog"));
        assertEquals(null, cm.getWordFromString("cat"));
    }

    @Test
    void testGetListOfWordFromString() {
        Word w = new Word("dog","dog","animal",true,false);
        cm.getAllWords().add(w);

        List<Word> result = cm.getListOfWordFromString("dog");

        assertEquals(1, result.size());

        List<Word> fail = cm.getListOfWordFromString("cat");

        assertEquals(null, fail);
    }

    @Test
    void testGetTagFromString() {
        Tag t = new Tag("rah", "thing");
        cm.getAllTags().add(t);

        assertEquals(t, cm.getTagFromString("rah"));
        assertEquals(null, cm.getTagFromString("not rah"));
    }

}