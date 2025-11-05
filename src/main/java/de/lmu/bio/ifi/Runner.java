package de.lmu.bio.ifi;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        //Othello.printBool(Othello.toBooleanArray(o.color));
        o.addAPoint(Othello.WHITE,5,4);
        o.addAPoint(Othello.WHITE,6,4);
        o.addAPoint(Othello.WHITE,5,3);
        o.addAPoint(Othello.BLACK,0,2);
        System.out.println(o.toString());
        Othello.printBool(Othello.toBooleanArray(o.searchLeft(o.rightMovesBlack(o.board,o.color),o.getWhite(),o.color)));

    }
}
