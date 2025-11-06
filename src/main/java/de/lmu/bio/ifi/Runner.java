package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        //Othello.printBool(Othello.toBooleanArray(o.color));
        System.out.println(o.toString());
        o.makeMove(Othello.BLACK,3,2);
        o.makeMove(Othello.WHITE,4,2);
        o.makeMove(Othello.BLACK,5,2);
        System.out.println(o.toString());

    }
}
