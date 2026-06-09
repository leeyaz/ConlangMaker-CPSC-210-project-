package ui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.fail;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;
import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Affix;
import model.ConlangMaker;
import model.Event;
import model.EventLog;
import model.GrammarRule;
import model.GrammarTag;
import model.Morpheme;
import model.Tag;
import model.Word;

// extrapolated by examples from:
// https://docs.oracle.com/javase/tutorial/uiswing/examples/components/index.html
// AlarmSystem from the CPSC210 repo
@ExcludeFromJacocoGeneratedReport
public class ConlangMakerSwingUI extends JFrame {
    private JTextArea dataArea;
    private CardLayout cardLayout;
    private JPanel inputPanel;

    private ConlangMaker cm;

    public ConlangMakerSwingUI() {
        cm = new ConlangMaker();

        setTitle("Conlang Maker");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //https://docs.oracle.com/javase/tutorial/uiswing/events/windowlistener.html
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                printLog();
            }
        });

        setLayout(new BorderLayout());

        add(createButtonsPanel(), BorderLayout.NORTH);
        add(createInputPanel(), BorderLayout.CENTER);
        add(createDataPanel(), BorderLayout.EAST);

        setVisible(true);
    }

    //
    //EFFECTS: prints the EventLog out to console
    private void printLog() {
        for (Event event : EventLog.getInstance()) {
            System.out.println(event.toString());
        }
    }

    @SuppressWarnings("methodlength")
    //EFFECTS: creates the panel wth all the buttons
    private JPanel createButtonsPanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 6));

        List<String> buttons = List.of(
                "Create Word", "Create Affix", "Create Rule", "Combine Words",
                "Check Grammar", "Direct Translate", "Search By Tag", "Get Specs",
                "Delete", "Save Conlang", "Load Conlang", "Instructions"
        );

        for (String label : buttons) {
            JButton button = new JButton(label);

            //https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
            //https://blog.nashtechglobal.com/anonymous-functions-in-java-begineers/
            //https://stackoverflow.com/questions/29441968/how-does-addactionlistenere-work-is-it-better-than-an-actionlistener
            button.addActionListener(e -> {
                switch (label) {
                    case "Create Word":
                        cardLayout.show(inputPanel, "createWord");
                        break;
                    case "Create Affix":
                        cardLayout.show(inputPanel, "createAffix");
                        break;
                    case "Create Rule":
                        cardLayout.show(inputPanel, "createRule");
                        break;
                    case "Combine Words":
                        cardLayout.show(inputPanel, "combineWords");
                        break;
                    case "Check Grammar":
                        cardLayout.show(inputPanel, "checkGrammar");
                        break;
                    case "Direct Translate":
                        cardLayout.show(inputPanel, "directTranslate");
                        break;
                    case "Search By Tag":
                        cardLayout.show(inputPanel, "searchByTag");
                        break;
                    case "Get Specs":
                        cardLayout.show(inputPanel, "getSpecs");
                        break;
                    case "Delete":
                        cardLayout.show(inputPanel, "delete");
                        break;
                    case "Save Conlang":
                        cardLayout.show(inputPanel, "saveConlang");
                        break;
                    case "Load Conlang":
                        cardLayout.show(inputPanel, "loadConlang");
                        break;
                    case "Instructions":
                        cardLayout.show(inputPanel, "instructions");
                        break;
                }
            });

            panel.add(button);
        }

        return panel;
    }

    //https://docs.oracle.com/javase/tutorial/uiswing/layout/card.html
    //EFFECTS: creates panel where input may be required when 'Create Word', etc.
    private JPanel createInputPanel() {
        cardLayout = new CardLayout();
        inputPanel = new JPanel(cardLayout);

        inputPanel.add(createWordPanel(), "createWord");
        inputPanel.add(createAffixPanel(), "createAffix");
        inputPanel.add(createRulePanel(), "createRule");
        //inputPanel.add(combineWordsPanel(), "combineWords");
        inputPanel.add(outOfServicePanel(), "combineWords");
        inputPanel.add(checkGrammarPanel(), "checkGrammar");
        inputPanel.add(directTranslatePanel(), "directTranslate");
        inputPanel.add(searchByTagPanel(), "searchByTag");
        inputPanel.add(getSpecsPanel(), "getSpecs");
        inputPanel.add(deletePanel(), "delete");
        inputPanel.add(saveConlangPanel(), "saveConlang");
        inputPanel.add(loadConlangPanel(), "loadConlang");
        inputPanel.add(instructionsPanel(), "instructions");
        return inputPanel;
    }

    //EFFECTS: creates the panel where allWords, allAffixes, allTags, allRules are shown
    private JPanel createDataPanel() {

        JPanel panel = new JPanel();

        dataArea = new JTextArea(50, 25);
        dataArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(dataArea);

        panel.add(scroll);

        return panel;
    }

    //https://www.geeksforgeeks.org/java/stringbuilder-class-in-java-with-examples/
    //https://www.codecademy.com/resources/docs/java/array-list/forEach
    //EFFECTS: updates the data panel
    private void updateDataPanel() {
        StringBuilder text = new StringBuilder();

        text.append("All Words:\n");
        cm.getAllWords().forEach(w -> text.append(w).append("\n"));

        text.append("\nAll Affixes:\n");
        cm.getAllAffixes().forEach(w -> text.append(w).append("\n"));
        
        text.append("\nAll Tags:\n");
        cm.getAllTags().forEach(t -> text.append(t).append("\n"));
        
        text.append("\nAll Rules:\n");
        cm.getAllRules().forEach(t -> text.append(t).append("\n"));

        if (dataArea == null) {
            return;
        }
        
        dataArea.setText(text.toString()); 
    }

    @SuppressWarnings("methodlength")
    //https://stackoverflow.com/questions/34186291/how-do-i-lay-out-input-panel-with-multiple-textfields-and-ok-cancel-buttons
    //https://www.geeksforgeeks.org/java/java-swing-jcheckbox-examples/
    //https://zetcode.com/java/function-interface-supplier/
    //https://stackoverflow.com/questions/40244571/when-we-should-use-supplier-in-java-8
    //EFFECTS: panel for createWord
    private JPanel createWordPanel() {
        int columnLength = 10;
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        Word[] currentWord = new Word[] {new Word("", "", "", true, true)};

        JTextField wordField = new JTextField(columnLength);
        JTextField transField = new JTextField(columnLength);
        JTextField defField = new JTextField(columnLength);
        JCheckBox prefix = new JCheckBox("Prefix?", true);
        JCheckBox suffix = new JCheckBox("Suffix?", true);

        JButton submit = new JButton("Submit");

        addSpecsInputs(panel, wordField, transField, defField, prefix, suffix, "Word");

        panel.add(new JLabel("Tags"));
        panel.add(addTagsPanel(() -> {
            Word found = cm.getWordFromString(wordField.getText());
            if (found != null) {
                return found;
            }
            return currentWord[0];
        }));
        
        panel.add(new JLabel("Grammar Tags"));
        panel.add(addGrammarTagsPanel(() -> {
            Word found = cm.getWordFromString(wordField.getText());
            if (found != null) {
                return found;
            }
            return currentWord[0];
        }));
        panel.add(submit);
        
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Word word = currentWord[0];
                
                word.setWord(wordField.getText());
                word.setTrans(transField.getText());
                word.setDef(defField.getText());
                word.setPrefix(prefix.isSelected());
                word.setSuffix(suffix.isSelected());
                
                if (wordField.getText().isBlank() || transField.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "Word and/or Translation cannot be empty!",
                                                    "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (!cm.getListStringFromListWord(cm.getAllWords()).contains(word.getWord())) {
                    cm.addWordToAllWords(word);
                    updateDataPanel();
                    JOptionPane.showMessageDialog(null, "Word created successfully!");
                    currentWord[0] = new Word("", "", "", true, true);
                } else {
                    JOptionPane.showMessageDialog(null, "Word already exists!");
                }
            }
        });
        
        return panel;
    }

    //EFFECTS: adds a bunch of input options pertaining to word creation to the panel
    private void addSpecsInputs(JPanel panel, JTextField wordField, JTextField transField, JTextField defField,
                                    JCheckBox prefix, JCheckBox suffix, String str) {
        panel.add(new JLabel("Conlang " + str + " : (no space pls)"));
        panel.add(wordField);

        panel.add(new JLabel("Translation: (no space pls)"));
        panel.add(transField);

        panel.add(new JLabel("Definition:"));
        panel.add(defField);

        panel.add(prefix);
        panel.add(suffix);
    }

    @SuppressWarnings("methodlength")
    //https://docs.oracle.com/javase/tutorial/uiswing/layout/grid.html
    //https://www.geeksforgeeks.org/advance-java/java-actionlistener-in-awt/
    //EFFECTS: panel for adding tags
    private JPanel addTagsPanel(Supplier<Morpheme> morphemeSupplier) {
        JPanel panel = new JPanel(new GridLayout(0, 2));
        JTextField inputTag = new JTextField(10);
        JTextField inputDef = new JTextField(10);
        JButton addTag = new JButton("Add Tag");

        panel.add(new JLabel("Add Tag:"));
        panel.add(inputTag);

        panel.add(new JLabel("Tag Definition:"));
        panel.add(inputDef);

        panel.add(addTag);

        addTag.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Morpheme morpheme = morphemeSupplier.get();
                if (inputTag.getText().isBlank()) {
                    //tells the user that there is no tag to be added
                    JOptionPane.showMessageDialog(null, "Tag cannot be empty!",
                                             "Error", JOptionPane.ERROR_MESSAGE);
                } else if (cm.getListOfTagNames(morpheme.getTags()).contains(inputTag.getText())) {
                    JOptionPane.showMessageDialog(null, "You already added that tag!");
                } else if (cm.getAllTagNameList().contains(inputTag.getText())) {
                    //adds the preexisting tag ignores definition given (tells user that)
                    morpheme.addTag(cm.getTagFromString(inputTag.getText()));
                    JOptionPane.showMessageDialog(null, "Existing tag added.");
                } else {
                    //add tag with definition
                    Tag newTag = new Tag(inputTag.getText(), inputDef.getText());
                    cm.getAllTags().add(newTag);
                    morpheme.addTag(newTag);
                    updateDataPanel();
                    JOptionPane.showMessageDialog(null, "New tag created and added.");
                }
            }
          
        });

        return panel;
    }

    @SuppressWarnings("methodlength")
    //EFFECTS: panel for adding grammarTags
    private JPanel addGrammarTagsPanel(Supplier<Morpheme> morphemeSupplier) {
        JPanel panel = new JPanel(new GridLayout(0, 2));
        JButton addGramTags = new JButton("Add Grammar Tags");

        Map<GrammarTag, JToggleButton> buttons = new HashMap<>();

        for (GrammarTag gramTag : cm.getAllGramTags()) {
            JToggleButton tagButton = new JToggleButton(gramTag.toString());
            buttons.put(gramTag, tagButton);
            panel.add(tagButton);
        }

        panel.add(addGramTags);

        addGramTags.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Morpheme morpheme = morphemeSupplier.get();
                for (GrammarTag gramTag : buttons.keySet()) {
                    JToggleButton button = buttons.get(gramTag);

                    if (button.isSelected()) {
                        if (!morpheme.getGramTags().contains(gramTag)) {
                            morpheme.addGramTag(gramTag);
                        }
                    }
                }
                JOptionPane.showMessageDialog(null, "Added: "
                                                + cm.getStringFromListOfGramTags(morpheme.getGramTags()));
            }
        });

        return panel;
    }

    @SuppressWarnings("methodlength")
    //EFFECTS: panel for createAffix
    // note: basically a copy of createWordPanel except changed up word for affixes
    private JPanel createAffixPanel() {
        int columnLength = 10;
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        Affix[] currentAffix = new Affix[]{new Affix("", "", "", true, true)};

        JTextField wordField = new JTextField(columnLength);
        JTextField transField = new JTextField(columnLength);
        JTextField defField = new JTextField(columnLength);
        JCheckBox prefix = new JCheckBox("Prefix?", true);
        JCheckBox suffix = new JCheckBox("Suffix?", true);

        JButton submit = new JButton("Submit");

        addSpecsInputs(panel, wordField, transField, defField, prefix, suffix, "Affix");
        
        panel.add(new JLabel("Tags"));
        panel.add(addTagsPanel(() -> {
            Affix found = cm.getAffixFromString(wordField.getText());
            if (found != null) {
                return found;
            }
            return currentAffix[0];
        }));

        panel.add(new JLabel("Grammar Tags"));
        panel.add(addGrammarTagsPanel(() -> {
            Affix found = cm.getAffixFromString(wordField.getText());
            if (found != null) {
                return found;
            }
            return currentAffix[0];
        }));


        panel.add(submit);
        
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Affix affix = currentAffix[0];
                affix.setWord(wordField.getText());
                affix.setTrans(transField.getText());
                affix.setDef(defField.getText());
                affix.setPrefix(prefix.isSelected());
                affix.setSuffix(suffix.isSelected());
                
                if (wordField.getText().isBlank() || transField.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "Affix and/or Translation cannot be empty!",
                                                    "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (!cm.getListStringFromListWord(cm.getAllWords()).contains(affix.getWord())) {
                    cm.addAffixToAllAffixes(affix);
                    updateDataPanel();
                    JOptionPane.showMessageDialog(null, "Affix created successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Affix already exists!");
                }
            }
        });
        
        return panel;
    }

    //EFFECTS: shows an out of service image
    private JPanel outOfServicePanel() {
        JPanel panel = new JPanel();

        ImageIcon icon = new ImageIcon("./src/images/out_of_service.jpg");
        JLabel label = new JLabel(icon);

        panel.add(new JLabel("Out of Service because I do not know where the errors are coming from atp"));
        panel.add(label);

        return panel;
    }

    @SuppressWarnings("methodlength")
    //TODO: !!!!!!!!!!
    //EFFECTS: panel for combineWords
    private JPanel combineWordsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        List<JTextField> inputs = List.of(new JTextField(20), new JTextField(20));
        JButton submit = new JButton("Submit");
        List<JButton> options = List.of(new JButton(), new JButton());
        
        panel.add(combineWordsInputPanel(inputs.get(0), inputs.get(1), 1));
        panel.add(submit);
        panel.add(new JLabel("Words from this combination: "));
        panel.add(combineWordsInputPanel(options.get(0), options.get(1), 2));

        submit.addActionListener(e -> {
            cm.processCombinedWords(cm.getWordFromString(inputs.get(0).getText()), 
                                        cm.getMorphemeFromString(inputs.get(1).getText()));
            
            if (cm.getCreatedWords().isEmpty()) {
                JOptionPane.showMessageDialog(null, "No more options to combine!",
                                                "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                for (int i = 0; i < cm.getCreatedWords().size(); i++) {
                    options.get(i).setText(cm.getCreatedWords().get(i).toString() + " : " 
                                            + cm.getCreatedWords().get(i).getTrans());
                    options.get(i).setVisible(true);
                    selectCombinedWord(options, i);
                }
            }
        });

        return panel;
    }

    //EFFECTS: helper panel for combineWords
    private JPanel combineWordsInputPanel(JComponent input1, JComponent input2, int step) {
        JPanel panel = new JPanel();
        switch (step) {
            case 1:
                //initial enter
                panel.add(new JLabel("Enter Word: "));
                panel.add(input1);
                panel.add(new JLabel("Enter Word OR Affix: "));
                panel.add(input2);
                break;
            case 2:
                //button to choose which combined Word
                panel.add(input1);
                input1.setVisible(false);
                panel.add(input2);
                input2.setVisible(false);
                break;
        }
        return panel;
    }

    //EFFECTS: helper panel for combineWords, add details to the selected Word
    // basically panel for adding specs
    private JPanel selectCombinedWord(List<JButton> options, int index) {
        JPanel panel = new JPanel();
        panel.add(new JLabel("TEST"));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        Word currentWord = cm.getCreatedWords().get(index);
        JButton option = options.get(index);
        
        JTextField wordField = new JTextField();
        JTextField transField = new JTextField(10);
        JTextField defField = new JTextField(10);
        JCheckBox prefix = new JCheckBox("Prefix?", true);
        JCheckBox suffix = new JCheckBox("Suffix?", true);
        JButton submit = new JButton("Submit");

        JPanel lowerPanel = new JPanel();
        lowerPanel.setVisible(false);
        addSpecsInputs(lowerPanel, wordField, transField, defField, prefix, suffix, "Word");
        lowerPanel.add(submit);

        option.addActionListener(e -> {
            lowerPanel.setVisible(true);
            System.out.println("TEST");
        });

        submit.addActionListener(e -> {
            //todo
        });

        return panel;
    }

    @SuppressWarnings("methodlength")
    //EFFECTS: panel for createRule
    // note: much of this is reused from addGrammarTagsPanel
    private JPanel createRulePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        final GrammarRule[] ruleHolder = { new GrammarRule() };

        JButton clear = new JButton("Clear");
        JButton createRule = new JButton("Create Rule");
        JTextArea output = new JTextArea();
        output.setEditable(false);

        panel.add(output);
        panel.add(gramTagsForRulePanel(ruleHolder, output));
        panel.add(clear);
        panel.add(createRule);

        clear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ruleHolder[0] = new GrammarRule();
                output.setText("");
                cm.eventLogClearRule();
            }
        });

        createRule.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (ruleHolder[0].getRule().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Rule cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                } else if (cm.getListStringFromListRules(cm.getAllRules()).contains(ruleHolder[0].toString())) {
                    JOptionPane.showMessageDialog(null, "Rule already exists in All Rules!");
                } else {
                    cm.addRuleToAllRules(ruleHolder[0]);
                    updateDataPanel();
                    JOptionPane.showMessageDialog(null, "Rule successfully created!");
                    ruleHolder[0] = new GrammarRule();
                    output.setText("");
                    cm.eventLogClearRule();
                }
            }
        });

        return panel;
    }

    private JPanel gramTagsForRulePanel(GrammarRule[] ruleHolder, JTextArea output) {
        JPanel panel = new JPanel(new GridLayout(0, 2));

        for (GrammarTag gramTag : cm.getAllGramTags()) {
            JButton tagButton = new JButton(gramTag.toString());
            panel.add(tagButton);

            tagButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    ruleHolder[0].addGramTagToRule(gramTag);
                    output.setText(ruleHolder[0].toString());
                }
            });
        }

        return panel;
    }

    //EFFECTS: panel for checkGrammar
    private JPanel checkGrammarPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField input = new JTextField(10);
        JButton submit = new JButton("Submit");
        JTextArea output = new JTextArea();

        panel.add(new JLabel("Enter sentence in Conlang here: "));
        panel.add(input);
        panel.add(submit);
        panel.add(output);

        submit.addActionListener(e -> {
            List<Word> sentence = cm.getListOfWordFromString(input.getText());
            if (sentence == null) {
                output.setText("At least one word was misspelt. Cannot check grammar rules.");
            } else if (cm.checkRules(sentence)) {
                output.setText("Sentence is CORRECT according to at least one of your grammar rules!");
            } else {
                output.setText("Sentence is INCORRECT as it does not match any of your grammar rules");
            }
        });

        return panel;
    }

    //https://www.geeksforgeeks.org/java/java-swing-jsplitpane-examples/
    //https://www.geeksforgeeks.org/java/java-program-to-print-screen-resolution/
    //EFFECTS: panel for directTranslate
    private JPanel directTranslatePanel() {
        JPanel leftPanel = createTranslateSide("Enter ENGLISH to translate to CONLANG:", true);
        JPanel rightPanel = createTranslateSide("Enter CONLANG to translate to ENGLISH:", false);

        JSplitPane split = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                leftPanel,
                rightPanel
        );

        split.setResizeWeight(0.5);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(split, BorderLayout.CENTER);

        return panel;
    }

    //EFFECTS: creates one side of directTranslate
    private JPanel createTranslateSide(String labelText, boolean isItEngToCon) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField field = new JTextField(10);
        JButton submit = new JButton("Submit");
        JTextField translation = new JTextField(10);
        translation.setEditable(false);

        panel.add(new JLabel(labelText));
        panel.add(field);
        panel.add(submit);
        panel.add(new JLabel("Translation"));
        panel.add(translation);

        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isItEngToCon) {
                    translation.setText(cm.engToConlang(field.getText()));
                } else {
                    translation.setText(cm.conlangToEng(field.getText()));
                }
            }
        });

        return panel;
    }

    @SuppressWarnings("methodlength")
    //EFFECTS: panel for searchByTag
    private JPanel searchByTagPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField field = new JTextField(10);
        JButton submit = new JButton("Submit");
        JTextField wordsField = new JTextField(10);
        JTextField affixesField = new JTextField(10);

        wordsField.setEditable(false);
        affixesField.setEditable(false);

        panel.add(new JLabel("Enter tag: "));
        panel.add(field);
        panel.add(submit);
        panel.add(new JLabel("Words with this tag: "));
        panel.add(wordsField);
        panel.add(new JLabel("Affixes with this tag: "));
        panel.add(affixesField);

        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<String> words = new ArrayList<>();
                List<String> affixes = new ArrayList<>();

                if (cm.getTagFromString(field.getText()) == null) {
                    JOptionPane.showMessageDialog(null, "Tag doesn't exist!", "Error", JOptionPane.ERROR_MESSAGE);
                }

                cm.searchWordsAndAffixes(cm.getTagFromString(field.getText()), words, affixes);
                wordsField.setText(String.join("\n", words));
                affixesField.setText(String.join("\n", affixes));
            }
        });

        return panel;
    }

    @SuppressWarnings("methodlength")
    //https://www.geeksforgeeks.org/java/jradiobutton-java-swing/
    //https://stackoverflow.com/questions/2301123/how-do-i-use-the-button-group-swing-control-in-java
    //https://examples.javacodegeeks.com/java-development/desktop-java/swing/jradiobutton/get-selected-jradiobutton-from-buttongroup/
    //EFFECTS: panel for getSpecs
    private JPanel getSpecsPanel() {
        JPanel panel = new JPanel();
        ButtonGroup group = new ButtonGroup();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel typeLabel = new JLabel();
        List<String> radioButtons = List.of("Word", "Affix", "Tag");

        //see createButtonsPanel
        for (String label : radioButtons) {
            JRadioButton button = new JRadioButton(label);
            button.setActionCommand(label.toLowerCase());
            group.add(button);

            if (label.equals("Word")) {
                button.setSelected(true);
                typeLabel.setText("Enter " + button.getActionCommand() + " here:");
            }

            button.addActionListener(e -> {
                typeLabel.setText("Enter " + button.getActionCommand() + " here:");
            });

            panel.add(button);
        }

        JTextField field = new JTextField(10);
        JButton submit = new JButton("Submit");
        JTextArea output = new JTextArea(8, 20);
        output.setEditable(false);
        
        panel.add(typeLabel);
        panel.add(field);
        panel.add(submit);
        panel.add(output);

        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switch (group.getSelection().getActionCommand()) {
                    case "word":
                        getSpecsOfWord(field.getText(), output);
                        break;
                    case "affix":
                        getSpecsOfAffix(field.getText(), output);
                        break;
                    case "tag":
                        getSpecsOfTag(field.getText(), output);
                        break;
                }
            }
        });

        return panel;
    }

    //for the three methods below, copied parts from ConlangMakerUI
    //EFFECTS: gets specs of Word
    private void getSpecsOfWord(String text, JTextArea output) {
        Word word = cm.getWordFromString(text);
        if (word != null) {
            output.setText(
                    "Word: " + word.getWord()
                    + "\nDirect translation: " + word.getTrans()
                    + "\nDefinition: " + word.getDef()
                    + "\nPrefix? " + word.getPrefix()
                    + "\nSuffix? " + word.getSuffix()
                    + "\nTags: " + cm.getStringFromListOfTags(word.getTags())
                    + "\nGrammar Tags: " + cm.getStringFromListOfGramTags(word.getGramTags())
            );
            cm.eventLogGetSpecs("word", word.getWord(), "");
        } else {
            output.setText("!!! '" + text + "'' does not exist as a Word !!!");
            cm.eventLogGetSpecs("", "", "word");
        }
    }

    //EFFECTS: gets specs of Affix
    private void getSpecsOfAffix(String text, JTextArea output) {
        Affix affix = cm.getAffixFromString(text);

        if (affix != null) {
            output.setText(
                    "Affix: " + affix.getWord()
                    + "\nDirect translation: " + affix.getTrans()
                    + "\nDefinition: " + affix.getDef()
                    + "\nPrefix? " + affix.getPrefix()
                    + "\nSuffix? " + affix.getSuffix()
                    + "\nTags: " + cm.getStringFromListOfTags(affix.getTags())
                    + "\nGrammar Tags: " + cm.getStringFromListOfGramTags(affix.getGramTags())
            );
            cm.eventLogGetSpecs("affix", affix.getWord(), "");
        } else {
            output.setText("!!! '" + text + "'' does not exist as an Affix !!!");
            cm.eventLogGetSpecs("", "", "affix");
        }
    }

    //EFFECTS: gets specs of Tag
    private void getSpecsOfTag(String text, JTextArea output) {
        Tag tag = cm.getTagFromString(text);

        if (tag != null) {
            output.setText(
                    "Tag Name: " + tag.getTagName()
                    + "\nTag Definition: " + tag.getTagDef()
                    + "\nWords/Affixes with this Tag: " + "\n"
                    + cm.getStringFromListOfMorpheme(tag.getWords())
            );
            cm.eventLogGetSpecs("tag", tag.getTagName(), "");
        } else {
            output.setText("!!! '" + text + "'' does not exist as a Tag !!!");
            cm.eventLogGetSpecs("", "", "tag");
        }
    }

    @SuppressWarnings("methodlength")
    //EFFECTS: panel for delete
    // note: until addActionListener, top half pretty much copied off getSpecs
    private JPanel deletePanel() {
        JPanel panel = new JPanel();
        ButtonGroup group = new ButtonGroup();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel typeLabel = new JLabel();
        List<String> radioButtons = List.of("Word", "Affix", "Tag", "Rule");

        //see createButtonsPanel
        for (String label : radioButtons) {
            JRadioButton button = new JRadioButton(label);
            button.setActionCommand(label.toLowerCase());
            group.add(button);

            if (label.equals("Word")) {
                button.setSelected(true);
                typeLabel.setText("Enter " + button.getActionCommand() + " here:");
            }
            
            button.addActionListener(e -> {
                typeLabel.setText("Enter " + button.getActionCommand() + " here:");
            });

            panel.add(button);
        }

        JTextField field = new JTextField(10);
        JButton submit = new JButton("Delete");
        JTextArea output = new JTextArea(8, 20);
        output.setEditable(false);
        
        panel.add(typeLabel);
        panel.add(field);
        panel.add(submit);
        panel.add(output);

        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switch (group.getSelection().getActionCommand()) {
                    case "word":
                        if (cm.getWordFromString(field.getText()) != null) {
                            cm.getAllWords().remove(cm.getWordFromString(field.getText()));
                            output.setText("Deleted: " + field.getText() + " from all Words");
                            updateDataPanel();
                            cm.eventLogDelete(group.getSelection().getActionCommand(), field.getText());
                        } else {
                            output.setText("'" + field.getText() + "' does not exist as a word");
                            cm.eventLogDelete("", field.getText());
                        }
                        break;
                    case "affix":
                        if (cm.getAffixFromString(field.getText()) != null) {
                            cm.getAllAffixes().remove(cm.getAffixFromString(field.getText()));
                            output.setText("Deleted: " + field.getText() + " from all Affixes");
                            cm.eventLogDelete(group.getSelection().getActionCommand(), field.getText());
                            updateDataPanel();
                        } else {
                            output.setText("'" + field.getText() + "' does not exist as an affix");
                            cm.eventLogDelete("", field.getText());
                        }
                        break;
                    case "tag":
                        if (cm.getTagFromString(field.getText()) != null) {
                            cm.getAllTags().remove(cm.getTagFromString(field.getText()));
                            output.setText("Deleted: " + field.getText() + " from all Tags");
                            cm.eventLogDelete(group.getSelection().getActionCommand(), field.getText());
                            updateDataPanel();
                        } else {
                            output.setText("'" + field.getText() + "' does not exist as a tag");
                            cm.eventLogDelete("", field.getText());
                        }
                        break;
                    case "rule":
                        if (cm.getRuleFromString(field.getText()) != null) {
                            cm.getAllRules().remove(cm.getRuleFromString(field.getText()));
                            output.setText("Deleted: " + field.getText() + " from all Rules");
                            updateDataPanel();
                            cm.eventLogDelete(group.getSelection().getActionCommand(), field.getText());
                        } else {
                            output.setText("'" + field.getText() + "' does not exist as a rule");
                            cm.eventLogDelete("", field.getText());
                        }
                        break;
                }
            }
        });

        return panel;
    }

    //TODO: later if time
    // private void delete(String itemString, List<?> list, String type,
    //                       String typePlural, Consumer<String> operation) {
    //     if (cm.getRuleFromString(itemString) != null) {
    //         cm.getAllRules().remove(cm.getRuleFromString(field.getText()));
    //         output.setText("Deleted: " + field.getText() + " from all Rules");
    //         updateDataPanel();
    //     } else {
    //         output.setText("'" + field.getText() + "' does not exist as a rule");
    //     }
    //     break;
    // }

    //EFFECTS: panel for save
    private JPanel saveConlangPanel() {
        JPanel panel = new JPanel();

        JTextField input = new JTextField(30);
        JButton save = new JButton("Save");

        panel.add(new JLabel("Enter name of Conlang: "));
        panel.add(input);
        panel.add(save);

        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String filename = "./data/" + input.getText().replaceAll("\\s+", "_") + ".json";
                if (cm.saveConlangMaker(filename)) {
                    JOptionPane.showMessageDialog(null, "Saved " + input.getText() + " to " + filename);
                } else {
                    JOptionPane.showMessageDialog(null, "Unable to write to file for " + input.getText(),
                                                    "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    //EFFECTS: panel for load
    private JPanel loadConlangPanel() {
        JPanel panel = new JPanel();

        JTextField input = new JTextField(30);
        JButton load = new JButton("Load");

        panel.add(new JLabel("Enter name of Conlang: "));
        panel.add(input);
        panel.add(load);

        load.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String filename = "./data/" + input.getText().replaceAll("\\s+", "_") + ".json";
                if (cm.loadConlangMaker(filename)) {
                    updateDataPanel();
                    JOptionPane.showMessageDialog(null, "Loaded " + input.getText() + " from " + filename);
                } else {
                    JOptionPane.showMessageDialog(null, "Unable to read file for " + input.getText(),
                                                    "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    //https://stackoverflow.com/questions/299495/how-to-add-an-image-to-a-jpanel
    //https://stackoverflow.com/questions/18027833/adding-image-to-jframe
    //EFFECTS: panel for instructions (for image requirement)
    private JPanel instructionsPanel() {
        JPanel panel = new JPanel();

        ImageIcon icon = new ImageIcon("./src/images/RAHHH.png");
        JLabel label = new JLabel(icon);

        panel.add(new JLabel("Nonsense here! i did not write 'Instructions' in my README!"));
        panel.add(label);

        return panel;
    }
}