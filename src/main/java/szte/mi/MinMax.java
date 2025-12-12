//package szte.mi;
//
//import de.lmu.bio.ifi.GameStatus;
//import de.lmu.bio.ifi.Othello;
//
//import java.util.Random;
//
//public class Something implements Player {
//    boolean blackgame; //true, if we are first to play so Black
//    long time;
//    Random rnd;
//    public Othello game;
//    int cornerScore = 45 * 64;
//    int nearScore = -50 * 64;
//
//    @Override
//    public void init(int order, long t, Random rnd) {
//        blackgame = order == 0;
//        this.time = t;
//        this.rnd = rnd;
//        game = new Othello();
//    }
//
//    @Override
//    public Move nextMove(Move prevMove, long tOpponent, long t) {
//        if (prevMove != null) {
//            game.setCurrent(!blackgame);
//            game.makeMove(!blackgame, prevMove.x, prevMove.y);
//        }
//        game.setCurrent(blackgame);
//
//        if (game.getPossibleMovesLong(blackgame) != 0) {
//
//
//            return pos.get(maxIndex);
//
//            //when there is no move
//        } else {
//            return null;
//        }
//    }
//
//    //minMax algorithm giving a score depending on the eval function
//    public int minMaxing(Othello o, int depth, boolean maximizingPlayer) {
//        if (depth == 0 || o.gameStatus() != GameStatus.RUNNING) {
//            return evalMobil(maximizingPlayer, o);
//        }
//
//        if (maximizingPlayer) {
//            int value = -2000;
//
//
//            for ()
//
//        }
//
//
//    }
//
//
//    //makes a score from the player Mobility
////enemy is false, if the enemy starts and true if you start
////i am black when i start so true
//    public int evalMobil(boolean me, Othello f) {
//        int moveCount = Long.bitCount(f.getBoard());
//        int numberscore = 0;
//        if (!me) {
//            numberscore = moveCount * Long.bitCount(f.getWhite());
//        } else {
//            numberscore = moveCount * Long.bitCount(f.getColor());
//        }
////
//
//        return (64 - moveCount) * Long.bitCount(f.getPossibleMovesLong(!me)) - numberscore;
//    }
//
//    private int calculatePositionScore(Move move) {
//        int score = 0;
//
//        // Corners (good positions)
//        if ((move.x == 0 && move.y == 0) ||
//                (move.x == 0 && move.y == 7) ||
//                (move.x == 7 && move.y == 0) ||
//                (move.x == 7 && move.y == 7)) {
//            score = cornerScore;
//        }
//
//        // Adjacent to corners (bad positions - X-squares and C-squares)
//        if ((move.x == 1 && move.y == 0) ||
//                (move.x == 0 && move.y == 1) ||
//                (move.x == 1 && move.y == 1) ||
//                (move.x == 0 && move.y == 6) ||
//                (move.x == 1 && move.y == 6) ||
//                (move.x == 1 && move.y == 7) ||
//                (move.x == 6 && move.y == 0) ||
//                (move.x == 6 && move.y == 1) ||
//                (move.x == 7 && move.y == 1) ||
//                (move.x == 6 && move.y == 7) ||
//                (move.x == 7 && move.y == 6) ||
//                (move.x == 6 && move.y == 6)) {
//            score = nearScore;
//        }
//
//        return score;
//    }
//
//    public static int max(int[] arr) {
//        int m = arr[0];
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] > m) {
//                m = arr[i];
//            }
//        }
//        return m;
//    }
//
//    public static int min(int[] arr) {
//        int m = arr[0];
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] < m) {
//                m = arr[i];
//            }
//        }
//        return m;
//    }
//
//    public static void printhelp(Move m, boolean b) {
//        System.out.println("System.out.println(o.makeMove(Othello." + (b ? "BLACK" : "WHITE") + "," + m.x + "," +
//                m.y + "));");
//    }
//}
