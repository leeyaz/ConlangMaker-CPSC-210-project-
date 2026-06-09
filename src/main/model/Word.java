package model;

public class Word extends Morpheme {
    public Word(String word, String directTrans, String def, boolean prefix, boolean suffix) {
        super(word, directTrans, def, prefix, suffix, true); 
    }
    //might make this into an interface in the future
}
