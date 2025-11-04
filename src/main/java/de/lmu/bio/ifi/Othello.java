package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.*;
import java.util.stream.Collectors;

public class Othello implements Game {
    //tells if there is something set start with nothing set
    long board = 0L;
    //tells if its white (0) or black (1), start with all white
    long color = 0L;
    final static boolean WHITE = false; //Player 2
    final static boolean BLACK = true; //Player 1
    boolean current = BLACK;
    //map of columns can be transformed to any column or row
    Map<Integer, Long> col = Map.ofEntries(
            Map.entry(1, 1L),
            Map.entry(2, 257L),
            Map.entry(3, 65793L),
            Map.entry(4, 16843009L),
            Map.entry(5, 4311810305L),
            Map.entry(6, 1103823438081L),
            Map.entry(7, 282578800148737L),
            Map.entry(8, 72340172838076673L)
    );
    private long k1;

    public Othello() {
        addAPoint(WHITE,3,3);
        addAPoint(BLACK,4,3);
        addAPoint(WHITE,4,4);
        addAPoint(BLACK,3,4);
    }


    //outermost layer
    public boolean makeMove(boolean playerOne, int x, int y) {
        return true;
    }

    public GameStatus gameStatus() {
        //add something for no legal moves
        if (board == -1L) {
            if (Long.bitCount(color) == 32) {
                return GameStatus.DRAW;
            } else {
                if (Long.bitCount(color) < 32) {
                    return GameStatus.PLAYER_2_WON;
                } else {
                    return GameStatus.PLAYER_1_WON;
                }
            }
        }
        return GameStatus.RUNNING;
    }

    public List<Move> getPossibleMoves(boolean playerOne) {
        return new ArrayList<>();
    }



    //changing stuff methods:
    //adding a point to the Array. x, y < 8
    public void addAPoint(boolean player, int x, int y) {
        board = conditionalAnd(true, board, x, y);
        color = conditionalAnd(player, color, x, y);

    }

    public long whiteBoard(){
        return board & ~color;
    }

    //set a columns and rows
    public long setCol(long vector, int xStart, int xFinish, int y) {
        long l = col.get(Math.abs(xStart-xFinish)+1) << xStart*8 + y;
        return vector | l;
    }

    public long setRow(long vector, int yStart,int  yFinish, int x) {
        long l = col.get(Math.abs(yStart-yFinish)+1);
        l = flipDiag(l);
        l <<= x*8 + yStart;
        return vector | l;
    }

    /**
     * from https://www.chessprogramming.org/Flipping_Mirroring_and_Rotating
     * Flip a bitboard about the diagonal a1-h8.
     * Square h1 is mapped to a8 and vice versa.
     *
     * @param vector any bitboard
     * @return bitboard x flipped about diagonal a1-h8
     */
    public long flipDiag(long vector) {
        long t;
        long k1 = 0x5500550055005500L;
        long k2 = 0x3333000033330000L;
        long k4 = 0x0f0f0f0f00000000L;
        t = k4 & (vector ^ (vector << 28));
        vector ^= t ^ (t >> 28);
        t = k2 & (vector ^ (vector << 14));
        vector ^= t ^ (t >> 14);
        t = k1 & (vector ^ (vector << 7));
        vector ^= t ^ (t >> 7);
        return vector;
    }

    //bitvector ideas from https://www.baeldung.com/java-bitwise-operators
    private long conditionalAnd(boolean cond, long vector, int x, int y) {
        return vector | ((cond ? 1L : 0L) << y * 8 + x);
    }

    //checking methods
    //true, if all the bits are set
    private boolean isSetAll(long vector) {
        long n = vector & board;
        return n == vector;
    }

    private boolean isSetAny(long vector) {
        long n = vector & board;
        return !(n == 0);
    }

    public long rightMovesBlack(long board) {
        board <<= 1L;
        board &= ~col.get(8);
        return board;
    }


    //debugging methods
    public static String getBinary(long numb) {
        //taken from
        // https://stackoverflow.com/questions/10401263/howto-print-long-in-binary
        StringBuilder help = new StringBuilder();
        for (int i = 0; i < Long.numberOfLeadingZeros((long) numb); i++) {
            help.append('0');
        }
        return help.append(Long.toBinaryString((long) numb)).toString();
    }

    public static boolean[][] toBooleanArray(long numb) {
        boolean[][] arr = new boolean[8][8];
        String help = getBinary(numb);
        for (int i = 0; i < 64; i++) {
            if (help.charAt(63 - i) == '1') {
                arr[i / 8][i % 8] = true;
            }
        }
        return arr;
    }

    public static void printBool(boolean[][] bool) {
        System.out.println(
                Arrays.stream(bool)
                        .map(Arrays::toString)
                        .collect(Collectors.joining("\n"))
        );
    }
}
