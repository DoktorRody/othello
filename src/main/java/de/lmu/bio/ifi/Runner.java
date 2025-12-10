package de.lmu.bio.ifi;

import szte.mi.MinMaxPlayer;
import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Runner {
    public static void main(String[] args) {
        MinMaxPlayer max = new MinMaxPlayer();
        max.init(1,500,new Random());

        max.nextMove(new Move(5,4),0,0);

        System.out.println(max.game.toString());


//        Othello o = new Othello();
//
//        o.addAPoint(Othello.BLACK,6,2);
//        o.addAPoint(Othello.BLACK,7,2);
//
//        o.addAPoint(Othello.WHITE,1,3);
//        o.addAPoint(Othello.WHITE,2,3);
//        o.addAPoint(Othello.WHITE,3,3);
//        o.addAPoint(Othello.WHITE,4,3);
//        o.addAPoint(Othello.WHITE,5,3);
//        o.addAPoint(Othello.BLACK,6,3);
//        o.addAPoint(Othello.BLACK,7,3);
//
//        o.addAPoint(Othello.WHITE,1,4);
//        o.addAPoint(Othello.WHITE,2,4);
//        o.addAPoint(Othello.WHITE,3,4);
//        o.addAPoint(Othello.WHITE,4,4);
//        o.addAPoint(Othello.WHITE,5,4);
//        o.addAPoint(Othello.WHITE,6,4);
//        o.addAPoint(Othello.BLACK,7,4);
//
//        o.addAPoint(Othello.BLACK,0,5);
//        o.addAPoint(Othello.WHITE,1,5);
//        o.addAPoint(Othello.BLACK,2,5);
//        o.addAPoint(Othello.BLACK,3,5);
//        o.addAPoint(Othello.BLACK,4,5);
//        o.addAPoint(Othello.BLACK,5,5);
//        o.addAPoint(Othello.BLACK,6,5);
//        o.addAPoint(Othello.BLACK,7,5);
//
//        o.addAPoint(Othello.WHITE,0,6);
//        o.addAPoint(Othello.BLACK,2,6);
//        o.addAPoint(Othello.BLACK,3,6);
//        o.addAPoint(Othello.WHITE,4,6);
//        o.addAPoint(Othello.WHITE,5,6);
//
//
//        o.addAPoint(Othello.BLACK,2,7);
//        o.addAPoint(Othello.BLACK,3,7);
//        o.addAPoint(Othello.BLACK,4,7);
//        o.addAPoint(Othello.BLACK,5,7);
//        o.addAPoint(Othello.BLACK,6,7);
//        o.addAPoint(Othello.BLACK,7,7);
//
//        o.setCurrent(Othello.WHITE);
//        System.out.println(o.toString());
//        Othello.printMoves(o.getPossibleMoves(Othello.WHITE));

//        Othello.printBool(Othello.toBooleanArray(o.rightMoves(o.getBoard(), o.board, 1,o.setCol(0, 0, 0, 7))));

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
