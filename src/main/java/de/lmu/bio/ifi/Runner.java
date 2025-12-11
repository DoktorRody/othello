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

        System.out.println(o.makeMove(Othello.BLACK,2,3));
        System.out.println(o.makeMove(Othello.WHITE,2,4));
        System.out.println(o.makeMove(Othello.BLACK,1,5));
        System.out.println(o.makeMove(Othello.WHITE,1,4));
        System.out.println(o.makeMove(Othello.BLACK,5,5));
        System.out.println(o.makeMove(Othello.WHITE,1,2));
        System.out.println(o.makeMove(Othello.BLACK,1,3));
        System.out.println(o.makeMove(Othello.WHITE,0,2));
        System.out.println(o.makeMove(Othello.BLACK,1,1));
        System.out.println(o.makeMove(Othello.WHITE,0,4));
        System.out.println(o.makeMove(Othello.BLACK,0,5));
        System.out.println(o.makeMove(Othello.WHITE,5,4));
        System.out.println(o.makeMove(Othello.BLACK,2,5));
        System.out.println(o.makeMove(Othello.WHITE,4,2));
        System.out.println(o.makeMove(Othello.BLACK,5,1));
        System.out.println(o.makeMove(Othello.WHITE,4,1));
        System.out.println(o.makeMove(Othello.BLACK,5,3));
        System.out.println(o.makeMove(Othello.WHITE,6,4));
        System.out.println(o.makeMove(Othello.BLACK,7,3));
        System.out.println(o.makeMove(Othello.WHITE,7,4));
        System.out.println(o.makeMove(Othello.BLACK,4,0));
        System.out.println(o.makeMove(Othello.WHITE,7,2));
        System.out.println(o.makeMove(Othello.BLACK,5,2));
        System.out.println(o.makeMove(Othello.WHITE,6,2));
        System.out.println(o.makeMove(Othello.BLACK,7,5));
        System.out.println(o.makeMove(Othello.WHITE,7,6));

        System.out.println(o.toString());
        System.out.println(o.makeMove(Othello.BLACK,0,3));
        System.out.println(o.toString());


        System.out.println(o.makeMove(Othello.WHITE,2,2));










        //System.out.println(o.makeMove(Othello.WHITE,3,7));



//        System.out.println(o.makeMove(Othello.BLACK,2,7));
//        System.out.println(o.makeMove(Othello.WHITE,1,6));
//        System.out.println(o.makeMove(Othello.BLACK,0,7));
//        System.out.println(o.makeMove(Othello.WHITE,3,6));
//        System.out.println(o.makeMove(Othello.BLACK,3,1));
//        System.out.println(o.makeMove(Othello.WHITE,1,7));
//        System.out.println(o.makeMove(Othello.BLACK,1,2));
//        System.out.println(o.makeMove(Othello.WHITE,0,1));
//        System.out.println(o.makeMove(Othello.BLACK,7,3));
//        System.out.println(o.makeMove(Othello.WHITE,7,2));
//        System.out.println(o.makeMove(Othello.BLACK,3,2));



//        o.setCurrent(Othello.WHITE);
//        System.out.println(o.makeMove(Othello.WHITE,5,1));
//        System.out.println(o.toString());
    }
}
