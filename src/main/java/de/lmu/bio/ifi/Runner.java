package de.lmu.bio.ifi;

import szte.mi.Move;
import szte.mi.RandomAi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Runner {
    public static void main(String[] args) {
        RandomAi play = new RandomAi();
        play.init(0,100,new Random());

        System.out.println((Othello.toArrayList(0)).isEmpty());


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
