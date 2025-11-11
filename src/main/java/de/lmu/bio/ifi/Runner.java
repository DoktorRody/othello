package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));


        System.out.println(o.makeMove(Othello.BLACK,5,4));
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));

        System.out.println(o.makeMove(Othello.WHITE,5,3));
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));

        o.makeMove(Othello.BLACK,4,2);
        System.out.println(o.toString());
        //hier
        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));

        o.makeMove(Othello.WHITE,5,5);
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));

        o.makeMove(Othello.BLACK,2,4);
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));

        o.makeMove(Othello.WHITE,2,3);
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));

        o.makeMove(Othello.BLACK,1,2);
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));
    }
}
