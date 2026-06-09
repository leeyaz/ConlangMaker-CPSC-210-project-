package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Affix;
import model.ConlangMaker;
import model.GrammarRule;
import model.GrammarTag;
import model.Morpheme;
import model.Tag;
import model.Word;
import model.ConlangMaker;

@ExcludeFromJacocoGeneratedReport
public class TestJson {
    
    //EFFECTS: checks if the parameters are in the word
    protected void checkWord(String name,
            String directTrans,
            String def,
            boolean prefix,
            boolean suffix,
            List<Tag> tags,
            List<GrammarTag> gramTags,
            Word word) {

        assertEquals(name, word.getWord());
        assertEquals(directTrans, word.getTrans());
        assertEquals(def, word.getDef());
        assertEquals(prefix, word.getPrefix());
        assertEquals(suffix, word.getSuffix());

        assertEquals(tags.size(), word.getTags().size());
        for (Tag tag : tags) {
            assertTrue(word.getTags().contains(tag));
        }

        assertEquals(gramTags.size(), word.getGramTags().size());
        for (GrammarTag gramTag : gramTags) {
            assertTrue(word.getGramTags().contains(gramTag));
        }
    }

    //EFFECTS: checks if the parameters are in the affix
    protected void checkAffix(String name,
            String directTrans,
            String def,
            boolean prefix,
            boolean suffix,
            List<Tag> tags,
            List<GrammarTag> gramTags,
            Affix affix) {

        assertEquals(name, affix.getWord());
        assertEquals(directTrans, affix.getTrans());
        assertEquals(def, affix.getDef());
        assertEquals(prefix, affix.getPrefix());
        assertEquals(suffix, affix.getSuffix());

        assertEquals(tags.size(), affix.getTags().size());
        for (Tag tag : tags) {
            assertTrue(affix.getTags().contains(tag));
        }

        assertEquals(gramTags.size(), affix.getGramTags().size());
        for (GrammarTag gramTag : gramTags) {
            assertTrue(affix.getGramTags().contains(gramTag));
        }
    }

    //EFFECTS: checks if the parameters are in the tag
    protected void checkTag(String tagName, String tagDef, List<? extends Morpheme> assocword, Tag tag) {
        assertEquals(tagName, tag.getTagName());
        assertEquals(tagDef, tag.getTagDef());
        assertEquals(assocword, tag.getWords());
    }

    //EFFECTS: checks if the parameters are in the rule
    protected void checkRule(List<GrammarTag> gramTagsOfRule, GrammarRule rule) {
        int i = 0;
        for (GrammarTag gramTag : gramTagsOfRule) {
            assertTrue(rule.getRule().get(i).equals(gramTag));
            i += 1;
        }
    }

    //EFFECTS: gets list of tags from list of tagNames
    protected List<Tag> getTags(List<String> tagNames, ConlangMaker cm) {
        List<Tag> tags = new ArrayList<>();
        for (String tagName : tagNames) {
            for (Tag tag : cm.getAllTags()) {
                if (tag.getTagName().equals(tagName)) {
                    tags.add(tag);
                }
            }
        }
        return tags;
    }

    //EFFECTS: gets list of gramTags from list of gramTagNames
    protected List<GrammarTag> getGramTags(List<String> tagNames) {
        List<GrammarTag> gramTags = new ArrayList<>();
        GrammarRule allGramTags = new GrammarRule();

        for (String tagName : tagNames) {
            for (GrammarTag gramTag : allGramTags.getAllGramTags()) {
                if (gramTag.getTagName().equals(tagName)) {
                    gramTags.add(gramTag);
                }
            }
        }
        return gramTags;
    }

    //EFFECTS: gets list of words from list of tagNames
    protected List<Word> getWords(List<String> wordNames, ConlangMaker cm) {
        List<Word> words = new ArrayList<>();
        for (String wordName : wordNames) {
            for (Word word : cm.getAllWords()) {
                if (word.getWord().equals(wordName)) {
                    words.add(word);
                }
            }
        }
        return words;
    }

    //EFFECTS: gets list of affixes from list of tagNames
    protected List<Affix> getAffixes(List<String> affixNames, ConlangMaker cm) {
        List<Affix> affixes = new ArrayList<>();
        for (String affixName : affixNames) {
            for (Affix affix : cm.getAllAffixes()) {
                if (affix.getWord().equals(affixName)) {
                    affixes.add(affix);
                }
            }
        }
        return affixes;
    }

    //EFFECTS: gets a list of words and/or affixes from list of tagNames
    protected List<Morpheme> getMorphemes(List<String> morphemeNames, ConlangMaker cm) {
        List<Morpheme> morphemes = new ArrayList<>();
        for (String morphemeName : morphemeNames) {
            for (Word word : cm.getAllWords()) {
                if (word.getWord().equals(morphemeName)) {
                    morphemes.add(word);
                }
            }
            for (Affix affix : cm.getAllAffixes()) {
                if (affix.getWord().equals(morphemeName)) {
                    morphemes.add(affix);
                }
            }
        }
        return morphemes;
    }

}
