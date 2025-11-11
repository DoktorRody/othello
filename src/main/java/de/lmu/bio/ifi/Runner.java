package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        //Othello.printBool(Othello.toBooleanArray(o.color));
        o.makeMove(Othello.BLACK,5,4);
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));
        o.makeMove(Othello.WHITE,5,3);
        o.getPossibleMoves(Othello.BLACK);
        o.makeMove(Othello.BLACK,4,2);
        o.getPossibleMoves(Othello.WHITE);
        o.makeMove(Othello.WHITE,5,5);
        o.getPossibleMoves(Othello.BLACK);
        o.makeMove(Othello.BLACK,2,4);
        o.getPossibleMoves(Othello.WHITE);
        o.makeMove(Othello.WHITE,2,3);
        o.getPossibleMoves(Othello.BLACK);
        o.makeMove(Othello.BLACK,1,2);
        System.out.println(o.toString());
    }
}
