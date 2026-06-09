package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestManipulateWord {
    private ManipulateWord mw;
    private Word root;
    private Affix affix;

    @BeforeEach
    void runBefore() {
        mw = new ManipulateWord();

        root = new Word("apple", "apple", "", true, true);
        affix = new Affix("pie", "pie", "", true, true);
    }

    @Test
    void testConstructor() {
        assertEquals(0, mw.getCreatedWords().size());
        assertEquals(0, mw.getSelectedWords().size());
    }

    @Test
    void testClearLists() {
        mw.getCreatedWords().add(root);
        mw.getSelectedWords().add(root);

        mw.clearLists();

        assertEquals(0, mw.getCreatedWords().size());
        assertEquals(0, mw.getSelectedWords().size());
    }

    @Test
    void testCombineBothDirections() {
        List<Word> result = mw.combine(root, affix);

        assertEquals(2, result.size());
        assertEquals("applepie", result.get(0).getWord());
        assertEquals("pieapple", result.get(1).getWord());
    }

    @Test
    void testCombineSingleDirection() {
        Word r = new Word("root", "r", "", true, false);
        Affix m = new Affix("aff", "a", "", false, true);

        List<Word> result = mw.combine(r, m);

        assertEquals(1, result.size());
        assertEquals("rootaff", result.get(0).getWord());
    }

    @Test
    void testInWordListTrueFalse() {
        List<Word> list = new ArrayList<>();
        list.add(root);

        assertTrue(mw.inWordList("apple", list));
        assertFalse(mw.inWordList("banana", list));
    }

    @Test
    void testGetWordInWordList() {
        List<Word> list = new ArrayList<>();
        list.add(root);

        assertEquals(root, mw.getWordInWordList("apple", list));
        assertEquals(null, mw.getWordInWordList("banana", list));
    }

    @Test
    void testSelectUpdatesWord() {
        Word created = new Word("test","test","",true,true);

        Word result = mw.select(created,"newTrans","newDef",false,true);

        assertEquals("newTrans", result.getTrans());
        assertEquals("newDef", result.getDef());
        assertFalse(result.getPrefix());
        assertTrue(result.getSuffix());
        assertEquals(1, mw.getSelectedWords().size());
    }

    @Test
    void testRemove() {
        Word w = new Word("hello","hello","",true,true);

        mw.getSelectedWords().add(w);

        mw.remove("hello");

        assertEquals(0, mw.getSelectedWords().size());
    }

    @Test
    void testRemoveNotFound() {
        Word w = new Word("hello","hello","",true,true);

        mw.getSelectedWords().add(w);

        mw.remove("bye");

        assertEquals(1, mw.getSelectedWords().size());
    }
}
