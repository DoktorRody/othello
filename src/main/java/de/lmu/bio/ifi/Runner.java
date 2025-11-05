package de.lmu.bio.ifi;

public class Runner {
    public static void main(String[] args) {
        Othello o = new Othello();
        //Othello.printBool(Othello.toBooleanArray(o.color));
        o.addAPoint(Othello.WHITE,5,4);
        o.addAPoint(Othello.WHITE,6,4);
        o.addAPoint(Othello.WHITE,5,3);
        o.addAPoint(Othello.BLACK,7,0);
        o.addAPoint(Othello.WHITE,1,0);
        o.addAPoint(Othello.WHITE,2,0);
        o.addAPoint(Othello.WHITE,3,0);
        o.addAPoint(Othello.WHITE,4,0);
        o.addAPoint(Othello.WHITE,5,0);
        o.addAPoint(Othello.WHITE,6,0);
        o.addAPoint(Othello.BLACK,0,2);
        o.addAPoint(Othello.BLACK,7,7);
        o.addAPoint(Othello.WHITE,3,0);
        o.addAPoint(Othello.WHITE,3,0);
        o.addAPoint(Othello.WHITE,3,5);
        System.out.println(o.toString());
        Othello.printBool(Othello.toBooleanArray(o.searchLeft(o.rightMoves(o.getWhite(),o.board,1,o.setCol(0,0,0,7)), o.getWhite(), o.color, 1,o.setCol(0,7,0,7))));

    }
}
