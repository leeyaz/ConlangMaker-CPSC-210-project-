# Conlang maker

## CPSC 210 project

### What will the application do?
- Be a *thing* for creating **your own conlang**.
    -  Create core words, prefixes, suffixes, grammar rules and exceptions.
        - Have words set up like building blocks made of components, and sentences like buildings.
        - **Enforce grammar rules** by ordering around grammarTags.
    - **Establish words** as nouns, pronouns, prepositions, verbs, adjectives, adverbs, and other things like fruits, buildings.
        - **Produce definitions** from a search.

### Who will use it?
- Myself for a personal worldbuilding project.
- Others with similar interests/who want to create a conlang.

### Why is this project of interest to you?
- For personal hobby purposes.
- To explore my understanding of language development. (super amature understanding as of now - but this is a computer science class and not a linguistic class so my understanding is only though experience/observation)

## User Stories
As a user, I want to...
#### Core words
- Create an arbritrary number of core words with definition(s) and a (1) direct translation for each and add it to a list of core words.
---
#### Tags
- Create and reuse an arbritrary number of tags associated with a core word(s) and add it to a list of tags.
- Be able to view the core words, its associated definition(s) and tags.
- Create a special tag for cases (nominative, prepositional, accusative, plural, etc.) under GrammarRule.
- Create a special tag for nouns, pronouns, verbs, adjectives, adverbs, interrogative, conjunction, determiners, preposition, interjection called GrammarTag.
---
#### Search
- Have all words, including mutations of words, be included in a search.
- Be able to search via tag.
---
#### Grammar Builder
- Build grammar order using GrammarRule and GrammarTag tags.
---
#### Grammar Checker
- Check if Conlang grammar is correct according to the Grammar Builder's grammar order.

---
#### Save Conlang
- Have the *option* to save the Conlang made to a file
- Have the *option* to load in a previously saved Conlang

---
#### Instructions for End User

- You can view the side panel that displays allWords, allAffixes, allTags and allRules, this panel will always stay on screen

- You can generate the first required action related to the user story "Create Word" by pressing the 'Create Word' button
    - There will be text boxes to fill in for 'word', 'direct translation', 'definition', 'tag', 'grammar tag'
    - There will be yes/no checkboxes for 'prefix', 'suffix'

    - if word is empty will not allow submit
    - if one of or both prefix and suffix is not checked off, will not allow submit
    - if word already exists in allWords, will show a warning and not allow user to submit
    - if tag or grammar tag is already added for the word, then will show a warning and not allow user to submit
    - otherwise, user can press the submit button and the word will be added to allWords

- You can generate the second required action related to the user story "Create Affix" by pressing the 'Create Affix' button
    - There will be text boxes to fill in for 'affix', 'direct translation', 'definition', 'prefix', 'suffix', 'tag', 'grammar tag'
    - There will be yes/no checkboxes for 'prefix', 'suffix'

    - if word is empty will not allow submit
    - if one of or both prefix and suffix is not checked off, will not allow submit
    - if affix already exists in allAffixes, will show a warning and not allow user to submit
    - if tag or grammar tag is already added for the affix, then will show a warning and not allow user to submit
    - otherwise, user can press the submit button and the affix will be added to allAffixes

- You can generate the third required action related to the user story "Create Grammar Rule" by pressing the 'Create Grammar Rule' button
    - The user may type out the grammarRule in the textbox by the order of the grammarRule made

    - if the rule is empty will not allow submit
    - if the rule already exists in allRules will not allow submit
    - otherwise, user can press the submit button and the rule will be added to allRules

- You can generate the fourth required action related to the user story "Search by Tag" by pressing the 'Search by Tag' button
    - the user may type in the tag name in the text box
    - after pressing submit, show the user all the words and affixes with the tag

    - if the tag does not exist, does not allow user to submit

- You can generate the fifth required action related to the user story "Direct Translate" by pressing the 'Direct Translate' button
    - the user may type in a sentence and pressing submit will directly translate that sentence according to the conlang, separated by space

    - if the word doesn't exist in allWords, then does not allow user to submit

- You can generate the sixth required action related to the user story "Get Specs" by pressing the 'Get Specs' button
    - the user may choose between 3 buttons: 'word', 'affix', 'tag'
    - after pressing one of the choices, enter the word/affix/tag and press submit to get specs on it

    - if the word/affix/tag doesn't exist, does not allow user to submit

- You can generate the seventh required action related to the user story "Delete" by pressing the 'Delete' button
    - the user may choose between 4 buttons: 'word', 'affix', 'tag', 'rule'
    - after pressing one of the choices, enter the word/affix/tag/rule and press submit to delete it from their corresponding 'All' lists

    - if the word/affix/tag/rule doesn't exist, does not allow user to submit

- You can generate the eigth required action related to the user story "Check Grammar" by pressing the 'Check Grammar' button
    - prompts the user to enter a sentence in the conlang
    - press submit and it will show the sentence made and the grammar rule used if it is gramatically correct
    - otherwise it will show the sentence made and a message saying that it is not gramatically correct

    - if any word in the sentence does not exist in AllWords, then willnot allow submit

- You can locate my visual components by opening the application and/or entering a function. (aka required action)

- You can save the state of my application (conlang made: allWords, allAffixes, allTags, allRules) by pressing 'Save Conlang'
- You can reload the state of my application (conlang made: allWords, allAffixes, allTags, allRules) by pressing 'Load Conlang'

Phase 4 Task 2:
Sun Mar 29 01:10:53 PDT 2026
Associated word called '' added to tag called 'thing'
Sun Mar 29 01:10:53 PDT 2026
Tag 'thing' added to Word called ''
Sun Mar 29 01:10:57 PDT 2026
GrammarTag 'adjective' added to Word called ''
Sun Mar 29 01:10:57 PDT 2026
GrammarTag 'determiner' added to Word called ''
Sun Mar 29 01:10:57 PDT 2026
GrammarTag 'adverb' added to Word called ''
Sun Mar 29 01:10:58 PDT 2026
Set word from '' to 'testWord'
Sun Mar 29 01:10:58 PDT 2026
Set trans from '' to 'hello'
Sun Mar 29 01:10:58 PDT 2026
Set def from '' to 'yee'
Sun Mar 29 01:10:58 PDT 2026
Set prefix from 'true' to 'false'
Sun Mar 29 01:10:58 PDT 2026
Set suffix from 'true' to 'false'
Sun Mar 29 01:10:58 PDT 2026
Added Word 'testWord' to allWords
Sun Mar 29 01:11:05 PDT 2026
Associated word called 'testWord' added to tag called 'yipee'
Sun Mar 29 01:11:05 PDT 2026
Tag 'yipee' added to Word called 'testWord'
Sun Mar 29 01:11:24 PDT 2026
Associated affix called '' added to tag called 'thing'
Sun Mar 29 01:11:24 PDT 2026
Tag 'thing' added to Affix called ''
Sun Mar 29 01:11:32 PDT 2026
Associated affix called '' added to tag called 'nope'
Sun Mar 29 01:11:32 PDT 2026
Tag 'nope' added to Affix called ''
Sun Mar 29 01:11:35 PDT 2026
GrammarTag 'preposition' added to Affix called ''
Sun Mar 29 01:11:35 PDT 2026
GrammarTag 'adverb' added to Affix called ''
Sun Mar 29 01:11:49 PDT 2026
Set word from '' to 'testAffix'
Sun Mar 29 01:11:49 PDT 2026
Set trans from '' to 'erm'
Sun Mar 29 01:11:49 PDT 2026
Set def from '' to 'idk'
Sun Mar 29 01:11:49 PDT 2026
Set prefix from 'true' to 'true'
Sun Mar 29 01:11:49 PDT 2026
Set suffix from 'true' to 'false'
Sun Mar 29 01:11:49 PDT 2026
Added Affix 'testAffix' to allAffixes
Sun Mar 29 01:11:58 PDT 2026
GrammarTag 'determiner' added to Rule '[]'
Sun Mar 29 01:12:00 PDT 2026
GrammarTag 'adjective' added to Rule '[determiner]'
Sun Mar 29 01:12:01 PDT 2026
GrammarTag 'adverb' added to Rule '[determiner, adjective]'
Sun Mar 29 01:12:02 PDT 2026
Added Rule '[determiner adjective adverb]' to allRules
Sun Mar 29 01:12:03 PDT 2026
Rule cleared
Sun Mar 29 01:12:05 PDT 2026
GrammarTag 'noun' added to Rule '[]'
Sun Mar 29 01:12:06 PDT 2026
GrammarTag 'propernoun' added to Rule '[noun]'
Sun Mar 29 01:12:07 PDT 2026
Added Rule '[noun propernoun]' to allRules
Sun Mar 29 01:12:08 PDT 2026
Rule cleared
Sun Mar 29 01:12:12 PDT 2026
GrammarTag 'propernoun' added to Rule '[]'
Sun Mar 29 01:12:12 PDT 2026
GrammarTag 'interjection' added to Rule '[propernoun]'
Sun Mar 29 01:12:12 PDT 2026
GrammarTag 'conjunction' added to Rule '[propernoun, interjection]'
Sun Mar 29 01:12:13 PDT 2026
Rule cleared
Sun Mar 29 01:12:18 PDT 2026
GrammarTag 'determiner' added to Rule '[]'
Sun Mar 29 01:12:20 PDT 2026
GrammarTag 'adverb' added to Rule '[determiner]'
Sun Mar 29 01:12:22 PDT 2026
Added Rule '[determiner adverb]' to allRules
Sun Mar 29 01:12:23 PDT 2026
Rule cleared
Sun Mar 29 01:12:32 PDT 2026
[testWord] does not match with any rules so it is INCORRECT
Sun Mar 29 01:12:39 PDT 2026
'[testWord, testWord]' successfully matched with rule [determiner adverb]
Sun Mar 29 01:12:44 PDT 2026
'[testWord, testWord, testWord]' successfully matched with rule [determiner adjective adverb]
Sun Mar 29 01:12:45 PDT 2026
'[testWord, testWord, testWord]' successfully matched with rule [determiner adjective adverb]
Sun Mar 29 01:12:50 PDT 2026
'[testWord, testWord, testWord, testWord]' does not match with any rules so it is INCORRECT
Sun Mar 29 01:12:50 PDT 2026
[testWord] does not match with any rules so it is INCORRECT
Sun Mar 29 01:13:11 PDT 2026
English 'hello' translated to '[testWord]'
Sun Mar 29 01:13:19 PDT 2026
English 'testWord' translated to '[<NONE>]'
Sun Mar 29 01:13:26 PDT 2026
English 'not an english word' translated to '[<NONE>, <NONE>, <NONE>, <NONE>]'
Sun Mar 29 01:13:31 PDT 2026
Conlang 'testWord' translated to '[hello]'
Sun Mar 29 01:13:36 PDT 2026
Conlang 'not a conlang word' translated to '[<NONE>, <NONE>, <NONE>, <NONE>]'
Sun Mar 29 01:13:42 PDT 2026
Searched by the tag 'thing', words: [testWord], affixes: [testAffix]
Sun Mar 29 01:13:45 PDT 2026
Searched by the tag 'yipee', words: [testWord], affixes: []
Sun Mar 29 01:13:49 PDT 2026
Searched by the tag 'nope', words: [], affixes: [testAffix]
Sun Mar 29 01:14:05 PDT 2026
Word '
Sun Mar 29 01:14:05 PDT 2026
Affix 'testAffix' put to Json
Sun Mar 29 01:14:05 PDT 2026
Tag 'thing' put to Json
Sun Mar 29 01:14:05 PDT 2026
Tag 'yipee' put to Json
Sun Mar 29 01:14:05 PDT 2026
Tag 'nope' put to Json
Sun Mar 29 01:14:05 PDT 2026
Rule '[determiner, adjective, adverb]' put to Json
Sun Mar 29 01:14:05 PDT 2026
Rule '[noun, propernoun]' put to Json
Sun Mar 29 01:14:05 PDT 2026
Rule '[determiner, adverb]' put to Json
Sun Mar 29 01:14:05 PDT 2026
Saved Conlang named './data/somethingHere.json'
Sun Mar 29 01:14:08 PDT 2026
Deleted the word 'testWord'
Sun Mar 29 01:14:15 PDT 2026
Unable to delete 'nothing'
Sun Mar 29 01:14:20 PDT 2026
Deleted the affix 'testAffix'
Sun Mar 29 01:14:24 PDT 2026
Unable to delete 'nothing'
Sun Mar 29 01:14:29 PDT 2026
Deleted the tag 'thing'
Sun Mar 29 01:14:34 PDT 2026
Unable to delete 'nothing'
Sun Mar 29 01:14:45 PDT 2026
Unable to delete ' [determiner adjective adverb]'
Sun Mar 29 01:14:52 PDT 2026
Deleted the rule '[determiner adjective adverb]'
Sun Mar 29 01:14:59 PDT 2026
Unable to delete 'nothing'
Sun Mar 29 01:15:10 PDT 2026
GrammarTag 'propernoun' added to Word called 'rah'
Sun Mar 29 01:15:10 PDT 2026
GrammarTag 'adjective' added to Word called 'rah'
Sun Mar 29 01:15:10 PDT 2026
GrammarTag 'verb' added to Word called 'rah'
Sun Mar 29 01:15:10 PDT 2026
Associated word called 'reee' added to tag called 'anotherTag'
Sun Mar 29 01:15:10 PDT 2026
Tag 'anotherTag' added to Word called 'reee'
Sun Mar 29 01:15:10 PDT 2026
GrammarTag 'interjection' added to Word called 'reee'
Sun Mar 29 01:15:10 PDT 2026
Associated affix called 'y' added to tag called ':('
Sun Mar 29 01:15:10 PDT 2026
Tag ':(' added to Affix called 'y'
Sun Mar 29 01:15:10 PDT 2026
GrammarTag 'interrogative' added to Affix called 'y'
Sun Mar 29 01:15:10 PDT 2026
Loaded Conlang named './data/okig.json'
Sun Mar 29 01:15:13 PDT 2026
Unable to get specs for affix that does not exist
Sun Mar 29 01:15:20 PDT 2026
Unable to get specs for tag that does not exist
Sun Mar 29 01:15:49 PDT 2026
[rah, reee] does not match with any rules so it is INCORRECT
Sun Mar 29 01:15:54 PDT 2026
'[reee, rah]' successfully matched with rule [interjection verb]
Sun Mar 29 01:16:03 PDT 2026
Associated word called 'testWord' added to tag called 'thing'
Sun Mar 29 01:16:03 PDT 2026
Tag 'thing' added to Word called 'testWord'
Sun Mar 29 01:16:03 PDT 2026
Associated word called 'testWord' added to tag called 'yipee'
Sun Mar 29 01:16:03 PDT 2026
Tag 'yipee' added to Word called 'testWord'
Sun Mar 29 01:16:03 PDT 2026
GrammarTag 'adjective' added to Word called 'testWord'
Sun Mar 29 01:16:03 PDT 2026
GrammarTag 'determiner' added to Word called 'testWord'
Sun Mar 29 01:16:03 PDT 2026
GrammarTag 'adverb' added to Word called 'testWord'
Sun Mar 29 01:16:03 PDT 2026
Associated affix called 'testAffix' added to tag called 'thing'
Sun Mar 29 01:16:03 PDT 2026
Tag 'thing' added to Affix called 'testAffix'
Sun Mar 29 01:16:03 PDT 2026
Associated affix called 'testAffix' added to tag called 'nope'
Sun Mar 29 01:16:03 PDT 2026
Tag 'nope' added to Affix called 'testAffix'
Sun Mar 29 01:16:03 PDT 2026
GrammarTag 'preposition' added to Affix called 'testAffix'
Sun Mar 29 01:16:03 PDT 2026
GrammarTag 'adverb' added to Affix called 'testAffix'
Sun Mar 29 01:16:03 PDT 2026
Loaded Conlang named './data/somethingHere.json'
Sun Mar 29 01:16:10 PDT 2026
Unable to load Conlang named './data/nothing.json'

Phase 4: Task 3

If I had more time to work on this project, I would refactor Morpheme to be a Map that stores a list of items that make a word (or a Map that stores String and boolean respectively). Same with Tags (store 2 strings in a list) and Rules (something like String : GrammarRule). Words would have associatedTags but tags would not have associatedWords, instead 'associatedWords' would be found from searching allWords with said tag. This way, there wouldn't be any potential contradictions where a Word may store a tag but the tag does not store the word.

Another change I would make is get rid of GrammarTag because it does nothing except extend Tag. Instead, grammarTags are marked with something (in the parameter?) that meant that it's supposed to be used as a grammarTag only so potential tags with the same name can exist alongside grammarTags that are already preset.

On the similar vein, I would also get rid of Word and Affix and use Morpheme for both the functionalities of Word and Affix. The Word and Affix classes do nothing except that Word declares the Morpheme to be solo and the Affix declares it to not be solo, which does nothing when you can just declare them as the Morpheme. Although, having the Word and Morpheme classes did make things a tad bit readable even though it is kind of redundant.

Lastly, I would have every method (beyond combineWords(ManipulateWord) and createRule/checkGrammar(Grammar)) in ConlangMaker to belong to its individual class and have them all collectively processed in ConlangMaker, so the UI will only need ConlangMaker, and also it would be more organized.
