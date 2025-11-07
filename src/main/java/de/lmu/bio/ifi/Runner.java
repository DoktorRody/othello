package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        //Othello.printBool(Othello.toBooleanArray(o.color));
        o.makeMove(Othello.BLACK,5,4);
        o.getPossibleMovesLong(Othello.BLACK);
        o.makeMove(Othello.WHITE,5,3);
        o.getPossibleMovesLong(Othello.BLACK);
        o.makeMove(Othello.BLACK,4,2);
        o.getPossibleMovesLong(Othello.BLACK);
        o.makeMove(Othello.WHITE,5,5);
        o.getPossibleMovesLong(Othello.BLACK);
        o.makeMove(Othello.BLACK,2,4);
        o.getPossibleMovesLong(Othello.BLACK);
        o.makeMove(Othello.WHITE,2,3);
        o.getPossibleMovesLong(Othello.BLACK);
        o.makeMove(Othello.BLACK,1,2);
        System.out.println(o.toString());
    }
}
