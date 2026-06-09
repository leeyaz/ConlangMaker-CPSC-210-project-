package model;

import java.util.ArrayList;
import java.util.List;

// EFFECTS: combines RootWord(s) with Affixe(s) to make Word(s)
public class ManipulateWord {
    List<Word> createdWords;
    List<Word> selectedWords;

    public ManipulateWord() {
        createdWords = new ArrayList<>();
        selectedWords = new ArrayList<>();
    }
 
    public List<Word> getCreatedWords() {
        return createdWords;
    }

    public void clearLists() {
        createdWords = new ArrayList<>();
        selectedWords = new ArrayList<>();
    }

    public List<Word>  getSelectedWords() {
        return selectedWords;
    }
    
    //TODO: combine
    // EFFECTS: produces list of combinations of root and morpheme
    // based on boolean values of prefix, suffix of both root
    // and morpheme, and produces a new word. set the translation to
    // a combination of root and morpheme in order of combination.
    // set definition to "", set prefix=suffix=solo to true (it can be changed later)
    // add new words to createdWords list
    // return the words that are created with the combination
    // NOTE: it is possible for combine to add up to 2 words to createdWords, eg: applepie, pieapple
    public List<Word> combine(Word root, Morpheme m) {
        if (root.getPrefix() && m.getSuffix()) {
            //do stuff
            Word newWord = new Word(root.getWord().concat(m.getWord()), //.concat from https://www.w3schools.com/java/ref_string_concat.asp
                                    String.join(" ", root.getTrans(), m.getTrans()), //String.join from https://www.w3schools.com/java/ref_string_join.asp 
                                    "",
                                    true,
                                    true);
            createdWords.add(newWord);
        }
        if (root.getSuffix() && m.getPrefix()) {
            //do stuff
            Word newWord = new Word(m.getWord().concat(root.getWord()), //.concat from https://www.w3schools.com/java/ref_string_concat.asp
                                    String.join(" ", m.getTrans(), root.getTrans()), //String.join from https://www.w3schools.com/java/ref_string_join.asp 
                                    "",
                                    true,
                                    true);
            createdWords.add(newWord);
        }

        EventLog.getInstance().logEvent(new Event("Possible word(s) from combination of '" 
                                            + root.getWord() + "' and '" + m.getWord() + "' created: "
                                            + createdWords.toString()));
        return createdWords;
    }

    //TODO: combineTags ?

    //TODO: inWordList
    // EFFECTS: checks if list has the word(String), and returns
    // true if it does, false otherwise
    public boolean inWordList(String w, List<Word> l) {
        for (Word word : l) {
            if (word.getWord().equals(w)) {
                return true;
            }
        }
        return false;
    }

    //TODO: getWordInWordList
    //EFFECTS: get the word from the wordlist based on the string word
    public Word getWordInWordList(String w, List<Word> l) {
        for (Word word : l) {
            if (word.getWord().equals(w)) {
                return word;
            }
        }
        return null;
    }

    //REQUIRES: original, compare both contain Word and are not empty
    //MODIFIES: List<Word> original
    //EFFECTS: removes WordsInCommon with compare, from original,
    // returns new original
    public List<Word> removesWordsInCommon(List<Word> original, List<Word> compare) {
        List<String> strOriginal = new ArrayList<>();
        List<String> strCompare = new ArrayList<>();

        for (Word word : original) {
            strOriginal.add(word.getWord());
        }

        for (Word word : compare) {
            strCompare.add(word.getWord());
        }
        
        for (String word : strCompare) {
            if (strOriginal.contains(word)) {
                strOriginal.remove(word);
            }
        }

        return original;
    }

    //REQUIRES: Word word, String trans, String def, boolean prefix, boolean suffix are not null
    //MODIFIES: selectedWords, this
    //EFFECTS: it creates a Word out of a stringWord with additional metrics.
    // if String trans is "", keep original concatenated translation, else update based on String trans
    // returns updated Word if word exists in createdWords and the trans, def, prefix and suffix are updated 
    // and added to selectedWords.
    // null otherwise.
    public Word select(Word word, String trans, String def, boolean prefix, boolean suffix) {
        if (word != null) {
            if (!trans.isEmpty()) {
                word.setTrans(trans);
            }
            word.setDef(def);
            word.setPrefix(prefix);
            word.setSuffix(suffix);
            selectedWords.add(word);

            EventLog.getInstance().logEvent(
                        new Event("Word '" + word.getWord()
                            + "': translation set: " + word.getTrans()
                            + ", definition set: " + word.getDef()
                            + ", prefix is " + prefix
                            + ", suffix is " + suffix));
            return word;
        } else {
            return null;
        }
    }

    //TODO: remove
    // EFFECTS: removes word(String) from selectedWords
    public List<Word> remove(String w) {
        if (inWordList(w, selectedWords)) {
            selectedWords.remove(getWordInWordList(w, selectedWords));
        }
        return selectedWords;
    }

}