package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.GrammarRule;
import model.GrammarTag;
import model.Tag;
import model.Word;
import persistence.JsonReader;
import model.ConlangMaker;

@ExcludeFromJacocoGeneratedReport
public class TestJsonReader extends TestJson {
    //alot from javaSerialization demo and modified

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            ConlangMaker cm = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testReaderEmptyConlangMaker() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyConlangMaker.json");
        try {
            ConlangMaker cm = reader.read();

            assertNotNull(cm.getAllWords());
            assertTrue(cm.getAllWords().isEmpty());
            
            assertNotNull(cm.getAllAffixes());
            assertTrue(cm.getAllAffixes().isEmpty());

            assertNotNull(cm.getAllTags());
            assertTrue(cm.getAllTags().isEmpty());

            assertNotNull(cm.getAllTags());
            assertTrue(cm.getAllRules().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderGeneralConlangMaker() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralConlangMaker.json");
        try {
            ConlangMaker cm = reader.read();

            assertEquals(1, cm.getAllWords().size());
            checkWord("tac", "cat","some feline animal",false,false,
                    getTags(List.of("thing", "animate"), cm),
                    getGramTags(List.of("noun")),
                    cm.getAllWords().get(0));
            assertEquals(1, cm.getAllAffixes().size());
            checkAffix("ta","past","marks past tense",false,true,
                    getTags(List.of(), cm),
                    getGramTags(List.of("verb")),
                    cm.getAllAffixes().get(0));
            assertEquals(2, cm.getAllTags().size());
            checkTag("thing", "some object", getWords(List.of("tac"), cm),
                    cm.getAllTags().get(0));
            checkTag("animate", "refers to living things", getWords(List.of("tac"), cm),
                    cm.getAllTags().get(1));
            assertEquals(1, cm.getAllRules().size());
            checkRule(getGramTags(List.of("noun", "verb")), cm.getAllRules().get(0));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}