package model;

public class Affix extends Morpheme {  
    public Affix(String word, String directTrans, String def, boolean prefix, boolean suffix) {
        super(word, directTrans, def, prefix, suffix, false); //solo is false on default
    }
    //might make this into an interface in the future
}
