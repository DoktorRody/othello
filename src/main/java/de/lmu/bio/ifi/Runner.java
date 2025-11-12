package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        System.out.println(o.toString());
        System.out.println("");

        o.addAPoint(Othello.BLACK,1,1);
        o.addAPoint(Othello.BLACK,2,1);
        o.addAPoint(Othello.BLACK,3,1);
        o.addAPoint(Othello.BLACK,1,2);

        o.addAPoint(Othello.WHITE,2,2);
        o.addAPoint(Othello.WHITE,3,2);
        o.addAPoint(Othello.WHITE,4,2);
        o.addAPoint(Othello.WHITE,5,2);

        o.addAPoint(Othello.BLACK,2,3);
        o.addAPoint(Othello.BLACK,3,3);
        o.addAPoint(Othello.BLACK,4,3);
        o.addAPoint(Othello.BLACK,5,3);
        o.addAPoint(Othello.BLACK,3,4);

        o.addAPoint(Othello.WHITE,4,4);
        o.addAPoint(Othello.WHITE,5,5);
        o.addAPoint(Othello.WHITE,6,6);

        System.out.println(o.toString());
        o.current = Othello.BLACK;
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));
        }
}
