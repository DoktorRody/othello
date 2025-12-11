package szte.mi;

import de.lmu.bio.ifi.GameStatus;
import de.lmu.bio.ifi.Othello;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class MinMaxPlayer implements Player {
    boolean blackgame; //true, if we are first to play so Black
    long time;
    Random rnd;
    public Othello game;
    int cornerScore = 45 * 64;
    int nearScore = -50 * 64;

    @Override
    public void init(int order, long t, Random rnd) {
        blackgame = order == 0;
        this.time = t;
        this.rnd = rnd;
        game = new Othello();
    }

    @Override
    public Move nextMove(Move prevMove, long tOpponent, long t) {
        if(prevMove != null){
            System.out.println("enemy Move: " + game.makeMove(!blackgame,prevMove.x, prevMove.y));
            printhelp(prevMove,!blackgame);
            game.setCurrent(blackgame);
        }

//        System.out.println("games current beginn: " + game.isCurrent());
//        System.out.println("blackgame: " + blackgame);

        List<Move> pos = game.getPossibleMoves(blackgame);

        System.out.println("What i think is legal:");
        Othello.printMoves(pos);
        System.out.println("What i think the game looks like:");
        System.out.println(game.toString() + "\n");

        if(pos != null && !pos.isEmpty()) {
            int[] eval = new int[pos.size()];
            for (int i = 0; i < pos.size(); i++){

                eval[i]= minMax(pos.get(i),4,blackgame,Integer.MIN_VALUE,Integer.MAX_VALUE,game);
            }

            // filter out the best move
            int maxIndex = 0;
            for (int i = 0; i < eval.length; i++) {
                if (eval[i] > eval[maxIndex]) {
                    maxIndex = i;
                }
            }

            System.out.println("eval Array"+ Arrays.toString(eval));
            System.out.println("best: "+ maxIndex);
            printhelp(pos.get(maxIndex),blackgame);
            System.out.println("my Move: " + game.makeMove(blackgame,pos.get(maxIndex).x,pos.get(maxIndex).y));
            game.setCurrent(!blackgame);
            return pos.get(maxIndex);

        //when there is no move
        } else {
            game.setCurrent(!blackgame);
            return null;
        }
    }

    //minMax algorithm giving a score depending on the eval function
    public int minMax(Move m, int depth, boolean maximizingPlayer, int alpha, int beta, Othello f){
        Othello futerMove = f.copyConst();
        futerMove.makeMove(maximizingPlayer, m.x, m.y);

        int positionScore = blackgame ? calculatePositionScore(m) : -calculatePositionScore(m);

        if(depth <= 0 || futerMove.gameStatus() != GameStatus.RUNNING){
            int mobilityScore = blackgame ? -evalMobil(maximizingPlayer,futerMove) : evalMobil(maximizingPlayer,futerMove);

            return maximizingPlayer ? mobilityScore + positionScore : mobilityScore - positionScore;
        }

        List<Move> pos = futerMove.getPossibleMoves(!maximizingPlayer);

        if(pos == null || pos.isEmpty()){
            return maximizingPlayer ? 25 * 64 : -25 * 64;
        }

        if(maximizingPlayer) {
            int maxEval = Integer.MIN_VALUE;

            for (Move move : pos) {

                int eval = minMax(move, depth-1, false, alpha, beta,futerMove);

                eval += positionScore;

                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);

                if(beta <= alpha)
                    break;
            }

            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;

            for (Move move : pos) {

                int eval = minMax(move, depth-1, true, alpha, beta,futerMove);

                eval -= positionScore;

                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);

                if(beta <= alpha)
                    break;
            }
            return minEval;
        }
    }



    //makes a score from the player Mobility
    public int evalMobil(boolean enemy,Othello f){
        int moveCount = Long.bitCount(f.getBoard());
        int numberscore = 0;
        if(!enemy){
            numberscore = moveCount * Long.bitCount(f.getWhite());
        }else{
            numberscore = moveCount * Long.bitCount(f.getColor());
        }
//  - numberscore (64 - moveCount) *
        return      (-Long.bitCount(f.getPossibleMovesLong(enemy)));
    }

    private int calculatePositionScore(Move move) {
        int score = 0;

        // Corners (good positions)
        if ((move.x == 0 && move.y == 0) ||
                (move.x == 0 && move.y == 7) ||
                (move.x == 7 && move.y == 0) ||
                (move.x == 7 && move.y == 7)) {
            score = cornerScore;
        }

        // Adjacent to corners (bad positions - X-squares and C-squares)
        if ((move.x == 1 && move.y == 0) ||
                (move.x == 0 && move.y == 1) ||
                (move.x == 1 && move.y == 1) ||
                (move.x == 0 && move.y == 6) ||
                (move.x == 1 && move.y == 6) ||
                (move.x == 1 && move.y == 7) ||
                (move.x == 6 && move.y == 0) ||
                (move.x == 6 && move.y == 1) ||
                (move.x == 7 && move.y == 1) ||
                (move.x == 6 && move.y == 7) ||
                (move.x == 7 && move.y == 6) ||
                (move.x == 6 && move.y == 6)) {
            score = nearScore;
        }

        return score;
    }

    public static int max(int[] arr) {
        int m = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > m) {
                m = arr[i];
            }
        }
        return m;
    }

    public static int min(int[] arr) {
        int m = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < m) {
                m = arr[i];
            }
        }
        return m;
    }

    public static void printhelp(Move m, boolean b){
        System.out.println("System.out.println(o.makeMove(Othello." + (b ? "BLACK" : "WHITE") + "," + m.x + "," +
                m.y + "));");
    }
}
