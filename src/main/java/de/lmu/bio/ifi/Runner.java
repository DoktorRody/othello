package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Runner {
    public static void main(String[] args) {
        List<Move> m = new ArrayList<>();
        m.add(new Move(2, 3));
        m.add(new Move(4, 1));
        m.add(new Move(1, 5));
        m.add(new Move(2, 4));
        m.add(new Move(2, 5));

        Othello.printMoves(m);
        System.out.println();
        Othello.printMoves(m);



//        Othello o = new Othello();
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));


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
