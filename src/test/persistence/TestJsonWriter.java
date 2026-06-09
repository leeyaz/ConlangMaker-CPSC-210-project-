package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Affix;
import model.GrammarRule;
import model.GrammarTag;
import model.Tag;
import model.Word;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.ConlangMaker;

@ExcludeFromJacocoGeneratedReport
public class TestJsonWriter extends TestJson {

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testWriterEmptyConlangMaker() {
        try {
            ConlangMaker cm = new ConlangMaker();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyConlangMaker.json");
            writer.open();
            writer.write(cm);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyConlangMaker.json");
            cm = reader.read();
            assertNotNull(cm.getAllTags());
            assertTrue(cm.getAllTags().isEmpty());

            assertNotNull(cm.getAllWords());
            assertTrue(cm.getAllWords().isEmpty());
            
            assertNotNull(cm.getAllAffixes());
            assertTrue(cm.getAllAffixes().isEmpty());

            assertNotNull(cm.getAllRules());
            assertTrue(cm.getAllRules().isEmpty());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    public void testWriterGeneralConlangMaker() {
        try {
            ConlangMaker cm = new ConlangMaker();
            initTestWriter(cm);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralConlangMaker.json");
            writer.open();
            writer.write(cm);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralConlangMaker.json");
            cm = reader.read();

            checkAllTestWriter(cm);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    //EFFECTS: helper for testWriterGeneralConlangMaker() 
    // writes Conlang down
    private void initTestWriter(ConlangMaker cm) {
        cm.getAllTags().add(new Tag("greetings", "what you say to people when you first see them"));
        cm.getAllTags().add(new Tag("negative", "expressing disagreement"));
        cm.getAllTags().add(new Tag("thing", "idk what to put here"));
        
        cm.getAllWords().add(new Word("olleh", "hello", "greeting", true, true));

        cm.getAllAffixes().add(new Affix("nu", "un", "negation", true, true));

        //make a grammar rule and add it to allRules
        GrammarRule rule = new GrammarRule();
        List<String> stringRule = List.of("interjection", "interjection");
        for (GrammarTag gramTag : getGramTags(stringRule)) {
            rule.getRule().add(gramTag);
        }
        cm.getAllRules().add(rule);

        //add tag to the first word 'olleh'
        for (Tag tag : getTags(List.of("greetings", "thing"), cm)) {
            cm.getAllWords().get(0).getTags().add(tag);
        }

        //add tags to the first affix 'nu'
        for (Tag tag : getTags(List.of("negative", "thing"), cm)) {
            cm.getAllAffixes().get(0).getTags().add(tag);
        }

        //add grammarTag 'interjection' to the first word 'olleh'
        GrammarTag interjection = getGramTags(List.of("interjection")).get(0);
        cm.getAllWords().get(0).getGramTags().add(interjection);
    }

    //EFFECTS: helper for testWriterGeneralConlangMaker() 
    // reads all of Conlang
    private void checkAllTestWriter(ConlangMaker cm) {
        assertEquals(1, cm.getAllWords().size());
        checkWord("olleh", "hello", "greeting", true, true, 
                    getTags(List.of("greetings", "thing"), cm), getGramTags(List.of("interjection")),
                    cm.getAllWords().get(0));

        assertEquals(1, cm.getAllAffixes().size());
        checkAffix("nu", "un", "negation", true, true,
                    getTags(List.of("negative", "thing"), cm), getGramTags(List.of()), cm.getAllAffixes().get(0));
        
        assertEquals(3, cm.getAllTags().size());
        checkTag("greetings", "what you say to people when you first see them", 
                    getWords(List.of("olleh"), cm), cm.getAllTags().get(0));
        checkTag("negative", "expressing disagreement", 
                    getAffixes(List.of("nu"), cm), cm.getAllTags().get(1));
        checkTag("thing", "idk what to put here", 
                    getMorphemes(List.of("olleh", "nu"), cm), cm.getAllTags().get(2));

        assertEquals(1, cm.getAllRules().size());
        checkRule(getGramTags(List.of("interjection", "interjection")), cm.getAllRules().get(0));
    }

}
