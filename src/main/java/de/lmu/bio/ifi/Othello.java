package de.lmu.bio.ifi;

import szte.mi.Move;

import java.util.*;
import java.util.stream.Collectors;

public class Othello implements Game {
    //Idee longs zu verwenden kommt von Volkov Vladyslav
    //tells if there is something set start with nothing set
    long board = 0L;
    //tells if its white (0) or black (1), start with all white
    long color = 0L;
    final static boolean WHITE = false; //Player 2 (O) ⬜
    final static boolean BLACK = true; //Player 1 (X) ⚫
    boolean current;
    int moves = 0;


    //map of columns can be transformed to any column or row
    Map<Integer, Long> col = Map.ofEntries(
            Map.entry(0, 0L),
            Map.entry(1, 1L),
            Map.entry(2, 257L),
            Map.entry(3, 65793L),
            Map.entry(4, 16843009L),
            Map.entry(5, 4311810305L),
            Map.entry(6, 1103823438081L),
            Map.entry(7, 282578800148737L),
            Map.entry(8, 72340172838076673L)
    );
    Map<Integer, Long> digUL = Map.ofEntries(
            Map.entry(0, 0L),
            Map.entry(1, 1L),
            Map.entry(2, 513L),
            Map.entry(3, 262657L),
            Map.entry(4, 134480512L),
            Map.entry(5, 68853957121L),
            Map.entry(6, 35253226045953L),
            Map.entry(7, 18049651735527937L),
            Map.entry(8, 9205322385119247871L)
    );
    Map<Integer, Long> digUR = Map.ofEntries(
            Map.entry(0, 0L),
            Map.entry(1, 128L),
            Map.entry(2, 16512L),
            Map.entry(3, 2113664L),
            Map.entry(4, 270549120L),
            Map.entry(5, 34630287488L),
            Map.entry(6, 4432676798592L),
            Map.entry(7, 567382630219904L),
            Map.entry(8, 72624976668147840L)
    );

    public Othello() {
        addAPoint(WHITE, 3, 3);
        addAPoint(BLACK, 4, 3);
        addAPoint(WHITE, 4, 4);
        addAPoint(BLACK, 3, 4);
        this.current = BLACK;
    }


    //outermost layer
    public boolean makeMove(boolean playerOne, int x, int y) {
        if (gameStatus() != GameStatus.RUNNING) {
            return false;
        }
        if (playerOne != current) {
            return false;
        }

        long mask = playerOne ? -1L : 0L;
        long player = (color & mask) | (getWhite() & ~mask);
        long enemy = (color & ~mask) | (getWhite() & mask);
        long pos = getPossibleMovesLong(playerOne);
        long move = conditionalOr(true, 0, x, y);

        if(pos == 0){
            //skip move
            return false;
        }

        if ((move & pos) == 0L) {
            return false;
        } else {
            long flip = flip(move, player, enemy);
            board |= flip;
            long p = playerOne ? -1L : 0L;
            color = (color & ~flip) | (flip & p);
            addAPoint(playerOne, x, y);
            current = !current;

            if(getPossibleMovesLong(!playerOne) == 0)
                current = !current;
        }
        return true;
    }

    public GameStatus gameStatus() {
        //ad something for no possible moves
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

    //list is empty, if there are no possible moves
    public List<Move> getPossibleMoves(boolean playerOne) {
        if (playerOne != current) {
            return null;
        }
        long result = getPossibleMovesLong(playerOne);
        return toArrayList(result);
    }

    public long getPossibleMovesLong(boolean playerOne) {
        long result = 0L;
        //use the boolean efficient to get the right players
        long mask = playerOne ? -1L : 0L;
        long player = (color & mask) | (getWhite() & ~mask);
        long enemy = (color & ~mask) | (getWhite() & mask);


        //check all direktions
        result |= searchLeft(rightMoves(enemy, board, 1, setCol(0, 0, 0, 7)), enemy, player, 1, setCol(0, 0, 0, 7));
        result |= searchLeft(rightMoves(enemy, board, 8, 0), enemy, player, 8, 0);
        result |= searchLeft(rightMoves(enemy, board, 7, setCol(0, 7, 0, 7)), enemy, player, 7, setCol(0, 7, 0, 7));
        result |= searchLeft(rightMoves(enemy, board, 9, setCol(0, 0, 0, 7)), enemy, player, 9, setCol(0, 0, 0, 7));

        result |= searchRight(leftMoves(enemy, board, 1, setCol(0, 7, 0, 7)), enemy, player, 1, setCol(0, 7, 0, 7));
        result |= searchRight(leftMoves(enemy, board, 8, 0), enemy, player, 8, 0);
        result |= searchRight(leftMoves(enemy, board, 7, setCol(0, 0, 0, 7)), enemy, player, 7, setCol(0, 0, 0, 7));
        result |= searchRight(leftMoves(enemy, board, 9, setCol(0, 7, 0, 7)), enemy, player, 9, setCol(0, 7, 0, 7));

        return result;
    }

    //takes a valid move, and flips all the stones, that should be flipped by it
    public long flip(long move, long player, long enemy) {
        long result = 0L;

        result |= propagationLeft(move, enemy, player, 1, setCol(0, 0, 0, 7),setCol(0, 0, 0, 7));
        result |= propagationLeft(move, enemy, player, 8, 0,0);
        result |= propagationLeft(move, enemy, player, 7, setCol(0, 7, 0, 7),setCol(0, 7, 0, 7));
        result |= propagationLeft(move, enemy, player, 9, setCol(0, 0, 0, 7),setCol(0, 0, 0, 7));

        result |= propagationRight(move, enemy, player, 1, setCol(0, 7, 0, 7),setCol(0, 7, 0, 7));
        result |= propagationRight(move, enemy, player, 8, 0,0);
        result |= propagationRight(move, enemy, player, 7, setCol(0, 0, 0, 7),setCol(0, 0, 0, 7));
        result |= propagationRight(move, enemy, player, 9, setCol(0, 7, 0, 7),setCol(0, 7, 0, 7));
        return result;
    }


    //changing stuff methods:
    //adding a point to the Array. x, y < 8
    public void addAPoint(boolean player, int x, int y) {
        board = conditionalOr(true, board, x, y);
        color = conditionalOr(player, color, x, y);

    }

    public long getWhite() {
        return board & ~color;
    }

    //set a columns and rows
    public long setCol(long vector, int x, int yStart, int yFinish) {
        long l = col.get(Math.abs(yStart - yFinish) + 1) << yStart * 8 + x;
        return vector | l;
    }

    public long setRow(long vector, int xStart, int xFinish, int y) {
        long l = col.get(Math.abs(xStart - xFinish) + 1);
        l = flipDiag(l);
        l <<= y * 8 + xStart;
        return vector | l;
    }

    public long setDiagUL(long vector, int xStart, int yStart, int length) {
        long l = digUL.get(length) << xStart + yStart * 8;
        return vector | l;
    }

    public long setDiagUR(long vector, int xStart, int yStart, int length) {
        long l = Long.rotateLeft(digUR.get(length), xStart + yStart * 8 - 7);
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
    public long conditionalOr(boolean cond, long vector, int x, int y) {
        return vector | ((cond ? 1L : 0L) << y * 8 + x);
    }

    public long andPos(long vector, int x, int y) {
        return vector & (1L << y * 8 + x);
    }

    //copy constructor
    public Othello copyConst(){
        Othello copy = new Othello();
        copy.board = this.board;
        copy.color = this.color;
        copy.current = this.current;
        return copy;
    }

    public long getBoard() {
        return board;
    }

    public long getColor() {
        return color;
    }

    public boolean isCurrent() {
        return current;
    }

    public void setBoard(long board) {
        this.board = board;
    }

    public void setColor(long color) {
        this.color = color;
    }

    public void setCurrent(boolean current) {
        this.current = current;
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

    //take the enemy's positions and the board, and tells you where you can play right to it
    //1 is for right, 8 is for going down, 7 down_left 9 down_right
    // combine this with search Left
    public long rightMoves(long opposite, long board, long direction, long boarderMask) {
        opposite <<= direction;
        opposite &= ~boarderMask;
        opposite &= ~board;
        return opposite;
    }

    //1 is for left, 8 is for going up, combine this with search Right
    //7 up_left 9 up_right
    public long leftMoves(long opposite, long board, long direction, long boarderMask) {
        opposite >>>= direction;
        opposite &= ~boarderMask;
        opposite &= ~board;
        return opposite;
    }

    //1 is for left, 8 is for going down, 7 down_right, 9 down_left
    public long searchLeft(long possible, long enemy, long player, long direction, long boarderMask) {
        long result = 0L;
        enemy &= ~boarderMask;
        player <<= direction;
        for (int i = 0; i < 6; i++) {
            player &= enemy;
            player <<= direction;
            result |= player;
        }
        return result & possible;
    }

    //1 is for right, 8 is for going up, 7 up_left, 9 up_right
    public long searchRight(long possible, long enemy, long player, long direction, long boarderMask) {
        long result = 0L;
        enemy &= ~boarderMask;
        player >>>= direction;
        for (int i = 0; i < 6; i++) {
            player &= enemy;
            player >>>= direction;
            result |= player;
        }
        return result & possible;
    }

    //like searchLeft, but returns the walked way,1 is for left, 8 is for going up, 7 up_right, 9 up_left
    public long propagationLeft(long possible, long enemy, long player, long direction, long boarderMask, long posMask) {
        long result = 0L;
        possible &= ~posMask;
        enemy &= ~boarderMask;
        possible >>>= direction;

        for (int i = 0; i < 6; i++) {
            possible &= enemy;
            result |= possible;
            possible >>>= direction;
        }
        return (result & (player << direction)) != 0L ? result : 0L;
    }

    //like searchRight, but returns the walked way, 1 is for right, 8 is for going down, 7 down_left, 9 down_right
    public long propagationRight(long possible, long enemy, long player, long direction, long boarderMask, long posMask) {
        long result = 0L;
        possible &= ~posMask;
        enemy &= ~boarderMask;
        possible <<= direction;

        for (int i = 0; i < 6; i++) {
            possible &= enemy;
            result |= possible;
            possible <<= direction;
        }
        return (result & (player >>> direction)) != 0L ? result : 0L;
    }

    //debugging methods
    public Move getMove(long move) {
        if (move == 0)
            return new Move(0, 0);
        int i = Long.numberOfTrailingZeros(move);
        return new Move(i % 8, i / 8);
    }

    public String toString() {
        String b = getBinary(board);
        String c = getBinary(color);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 64; i++) {
            if (b.charAt(63 - i) == '1') {
                if (c.charAt(63 - i) == '1') {
                    result.append("X ");
                } else {
                    result.append("O ");
                }
            } else {
                result.append(". ");
            }
            if ((i % 8) == 7) {
                result.deleteCharAt(result.length() - 1);
                result.append("\n");
            }
        }
        result.delete(result.length() - 1, result.length());
        return result.toString();
    }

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

    public static List<Move> toArrayList(long numb) {
        ArrayList<Move> arr = new ArrayList<>();
        String help = getBinary(numb);
        for (int i = 0; i < 64; i++) {
            if (help.charAt(63 - i) == '1') {
                arr.add(new Move(i % 8, i / 8));
            }
        }
        return arr;
    }

    public static List<Move> sortList(List<Move> list) {

        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {

                Move a = list.get(j);
                Move b = list.get(j + 1);

                boolean swap = false;

                // Vergleiche x
                if (a.x > b.x) {
                    swap = true;
                }
                // Wenn x gleich, vergleiche y
                else if (a.x == b.x && a.y > b.y) {
                    swap = true;
                }

                if (swap) {
                    list.set(j, b);
                    list.set(j + 1, a);
                }
            }
        }

        return list;
    }

    public static void printMoves(List<Move> l) {
        if (l == null) {
            System.out.println("No possible moves, because its the other players turn");
            return;
        }
        l = sortList(l);
        for (Move m : l) {
            System.out.println(m.x + " " + m.y);
        }
    }

    public static void printBool(boolean[][] bool) {
        System.out.println(
                Arrays.stream(bool)
                        .map(Arrays::toString)
                        .collect(Collectors.joining("\n"))
        );
    }
}
