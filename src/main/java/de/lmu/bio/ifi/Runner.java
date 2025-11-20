package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        System.out.println(o.toString());
        System.out.println("");

        o.addAPoint(Othello.BLACK,5,5);

        o.addAPoint(Othello.WHITE,4,5);
        o.addAPoint(Othello.WHITE,6,5);
        o.addAPoint(Othello.WHITE,6,6);
        o.addAPoint(Othello.WHITE,6,7);


        System.out.println(o.toString());
        Othello.printMoves(o.getPossibleMoves(Othello.BLACK));
        }
}
