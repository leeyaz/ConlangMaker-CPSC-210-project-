package model;

import java.util.ArrayList;
import java.util.List;

public class Grammar {
    private List<GrammarRule> rules;

    public Grammar() {
        rules = new ArrayList<>();
    }


    //getters
    public List<GrammarRule> getRules() {
        return rules;
    }

    public void addRule(GrammarRule rule) {
        rules.add(rule);
    }

    public void removeRule(GrammarRule rule) {
        rules.remove(rule);
    }

    /* This now exists in ConlangMaker (with prompting and all -  to check if 
    input is workable)

    //REQUIRES:
    //MODIFIES
    //EFFECTS: checks if the grammar is correct by converting each String word
    //         to a Word word, making the String sentence a Word sentence.
    //         then returns checkRules for that sentence.
    public boolean grammarChecker(String stringSentence) {
        String[] sentenceSplit = stringSentence.split("\\s+");

        //!!! get rid of after implementation exists
        List<Word> allWords = new ArrayList<>();

        //convert String sentence to Word sentence
        List<Word> sentence = new ArrayList<>();
        for (String word : sentenceSplit) {
            sentence.add(getWordFromString(word, allWords));
        }

        if (sentence.isEmpty()) {
            return false; //try-catch this later
        }
        
        return checkRules(sentence);
    }
        */


    //EFFECTS: helper for grammarChecker
    //check rule(s) in a sentence (must be same length)
    //with checkRule.
    public boolean checkRules(List<Word> sentence) {
        //finished checking all parts of the sentence with all rules
        //exit statement
        if (sentence.isEmpty()) {
            return true;
        }

        //cant have an empty rule

        //for each rule, checkRule, and if the sentence is not empty,
        //recurse with remaining sentence
        //(checkRule will automatically return false if rule.size() is greater than
        //sentence.size, so it will not remove more than the number of objects in the
        //sentence)
        for (GrammarRule rule : rules) {
            if (rule.getRule().size() != sentence.size()) {
                continue;
            } else if (checkRule(sentence, rule, 0)) {
                for (int i = 0; i < rule.getRule().size(); i++) {
                    sentence.remove(0);
                }
                return checkRules(sentence);
            }
        }

        EventLog.getInstance().logEvent(
                                new Event(sentence.toString()
                                        + " does not match with any rules so it is INCORRECT"));
        return false;
    }

    //EFFECTS: helper for checkRules
        //in the 'sentence', if there is one instance that
        //the words of the sentence follow the 'rule'; (that is, from the first Word's .getGramTags(),
        //it contains the index(0) of rule, then keep recursing while increasing the index by 1
        //checking if each Word's .getGramTags() contains the corresponding gramTag of the
        //same index of the Word in rule. continue until all gramTags of the rule are checked and true,
        //then true, else false.
    private boolean checkRule(List<Word> sentence, GrammarRule rule, int index) {
        //if sentence is not same length with the rule, return false
        //maybe partial matching nvm
        if (sentence.size() < rule.getRule().size()) {
            return false;
        }

        //exit statement
        if (index == rule.getRule().size()) {
            EventLog.getInstance().logEvent(
                new Event("'" + sentence.toString() + "' successfully matched with rule " + rule.toString()));
            return true;
        }

        //check each word in the sentence with its corresponding gramTag in the rule
        if (matchesTagAtLoc(sentence, rule, index)) {
            return checkRule(sentence, rule, index + 1);
        } else {
            return false; //stop statement
        }
    }

    //REQUIRES: sentence, rule, index are not null
    //EFFECTS: helper for checkRule, checks if the sentence's corresponding word contains
    // corresponding grammarTag from the grammarRule in the word's gramTags list
    // by checking if their literal String 'tagName' matches
    // returns true if it does, else false
    private boolean matchesTagAtLoc(List<Word> sentence, GrammarRule rule, int index) {
        List<GrammarTag> gramTagsFromWord = sentence.get(index).getGramTags();
        GrammarTag gramTagFromRule = rule.getRule().get(index);

        List<String> stringWordGramTags = new ArrayList<>();
        for (GrammarTag gramTag : gramTagsFromWord) {
            stringWordGramTags.add(gramTag.getTagName());
        }

        String stringRuleGramTag = gramTagFromRule.getTagName();

        /* HIghKEY SAVED THE DAY WHOOOOO
        System.out.println(
            "WORD TAGS: " + stringWordGramTags +
            " | RULE TAG: [" + stringRuleGramTag + "]"
        );
        */

        if (stringWordGramTags.contains(stringRuleGramTag)) {
            return true;
        } else {
            return false;
        }
        
    }


    /* 
    @Override
    public JSONObject toJson() {
        for (GrammarRule rule : rules) {

        }
    }
        */

    
}


