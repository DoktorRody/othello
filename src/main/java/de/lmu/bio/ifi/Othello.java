package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Othello implements Game{
    //tells if there is something set start with nothing set
    long isSet = 0L;
    //tells if its white (0) or black (1), start with all white
    long players = 0L;
    final static boolean WHITE = false;
    final static boolean BLACK = true;
    boolean  current = WHITE;

    public Othello(){
        addAPoint(WHITE,3,3);
        addAPoint(BLACK,4,3);
        addAPoint(WHITE,4,4);
        addAPoint(BLACK,3,4);
    }

    public boolean makeMove(boolean playerOne, int x, int y){
        return true;
    }

    public GameStatus gameStatus(){
        return GameStatus.RUNNING;
    }

    public List<Move> getPossibleMoves(boolean playerOne){
        return new ArrayList<>();
    }

    //changing stuff methods:
    //adding a point to the Array. x, y < 8
    private void addAPoint(boolean player, int x, int y){
        long mask = 1L <<  y*8 + x;
        isSet += mask;
        if(player) {
            players += mask;
        }
    }



    //debugging methods
    public static String getBinary(long numb){
        //taken from
        // https://stackoverflow.com/questions/10401263/howto-print-long-in-binary
        StringBuilder help = new StringBuilder();
        for(int i = 0; i < Long.numberOfLeadingZeros((long)numb); i++) {
            help.append('0');
        }
        return help.append(Long.toBinaryString((long)numb)).toString();
    }

    public static boolean[][] toBooleanArray(long numb){
        boolean[][] arr = new boolean[8][8];
        String help = getBinary(numb);
        for(int i = 0; i < 64; i++){
            if(help.charAt(63-i) == '1'){
                arr[i/8][i%8] = true;
            }
        }
        return arr;
    }

    public static void printBool(boolean[][] bool){
        System.out.println(
                Arrays.stream(bool)
                        .map(Arrays::toString)
                        .collect(Collectors.joining("\n"))
        );
    }
}
