package de.lmu.bio.ifi;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        Othello.printBool(Othello.toBooleanArray(o.isSet));
    }
}
