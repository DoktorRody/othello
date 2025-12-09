package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));

        o.makeMove(Othello.BLACK,2,3);
        o.makeMove(Othello.WHITE,2,2);
        o.makeMove(Othello.BLACK,5,4);
        o.makeMove(Othello.WHITE,1,3);
        o.makeMove(Othello.BLACK,0,3);
        o.makeMove(Othello.WHITE,0,4);
        o.makeMove(Othello.BLACK,1,1);
        o.makeMove(Othello.WHITE,0,2);
        o.makeMove(Othello.BLACK,5,3);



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
