package de.lmu.bio.ifi;

import szte.mi.MinMaxPlayer;
import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();

        o.addAPoint(Othello.BLACK,1,2);

        o.addAPoint(Othello.BLACK,2,1);
        o.addAPoint(Othello.BLACK,2,2);
        o.addAPoint(Othello.BLACK,2,3);

        o.addAPoint(Othello.BLACK,3,0);
        o.addAPoint(Othello.BLACK,3,2);
        o.addAPoint(Othello.BLACK,3,3);
        o.addAPoint(Othello.BLACK,3,4);
        o.addAPoint(Othello.WHITE,3,7);

        o.addAPoint(Othello.BLACK,4,0);
        o.addAPoint(Othello.BLACK,4,1);
        o.addAPoint(Othello.BLACK,4,2);
        o.addAPoint(Othello.BLACK,4,3);
        o.addAPoint(Othello.BLACK,4,4);
        o.addAPoint(Othello.WHITE,4,6);

        o.addAPoint(Othello.BLACK,5,0);
        o.addAPoint(Othello.BLACK,5,1);
        o.addAPoint(Othello.BLACK,5,2);
        o.addAPoint(Othello.BLACK,5,3);
        o.addAPoint(Othello.BLACK,5,4);
        o.addAPoint(Othello.WHITE,5,5);

        o.addAPoint(Othello.BLACK,6,0);
        o.addAPoint(Othello.WHITE,6,4);

        o.addAPoint(Othello.BLACK,7,0);
        o.addAPoint(Othello.WHITE,7,3);
        o.addAPoint(Othello.WHITE,7,4);
        o.addAPoint(Othello.WHITE,7,5);
        o.addAPoint(Othello.WHITE,7,6);


        o.setCurrent(Othello.BLACK);
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));

//        Othello.printBool(Othello.toBooleanArray(o.leftMoves(o.getWhite(), o.board, 1,o.setCol(0, 7, 0, 7))));

//        o.makeMove(Othello.BLACK,5,4);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));
//
//        o.makeMove(Othello.WHITE,5,3);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));
//
//        o.makeMove(Othello.BLACK,4,2);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));
//
//        o.makeMove(Othello.WHITE,5,5);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));
//
//        o.makeMove(Othello.BLACK,2,4);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));
//
//        o.makeMove(Othello.WHITE,2,3);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));
//
//        o.makeMove(Othello.BLACK,1,2);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));
    }
}
