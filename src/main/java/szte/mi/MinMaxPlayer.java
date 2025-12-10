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
    Othello game;
    int cornerScore = 50 * 64;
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
            game.makeMove(!blackgame,prevMove.x, prevMove.y);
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
            long rememberBoard = game.getBoard();
            long rememberColor = game.getColor();
            boolean rememberCurrent = game.isCurrent();
            for (int i = 0; i < pos.size(); i++){
                //resets
                game.setBoard(rememberBoard);
                game.setColor(rememberColor);
                game.setCurrent(rememberCurrent);

                //benefit for corners punishment for adjacent
                int score = calculatePositionScore(pos.get(i));
                eval[i]= minMax(pos.get(i),6,blackgame,Integer.MIN_VALUE,Integer.MAX_VALUE) + score;
            }

            // filter out the best move
            int maxIndex = 0;
            for (int i = 0; i < eval.length; i++) {
                if (eval[i] > eval[maxIndex]) {
                    maxIndex = i;
                }
            }

            //resets
            game.setBoard(rememberBoard);
            game.setColor(rememberColor);
            game.setCurrent(rememberCurrent);

            System.out.println("eval Array"+ Arrays.toString(eval));
            System.out.println("best: "+ maxIndex);
            game.makeMove(blackgame,pos.get(maxIndex).x,pos.get(maxIndex).y);
            return pos.get(maxIndex);

        //when there is no move
        } else {
            game.setCurrent(!game.isCurrent());
            return null;
        }
    }

    //minMax algorithm giving a score depending on the eval function
    public int minMax(Move m, int depth, boolean maximizingPlayer, int alpha, int beta){
        // ✨ SAVE state before making the move
        long rememberBoard = game.getBoard();
        long rememberColor = game.getColor();
        boolean rememberCurrent = game.isCurrent();

        game.makeMove(maximizingPlayer, m.x, m.y);

        if(depth <= 0 || game.gameStatus() != GameStatus.RUNNING){
            int result = evalMobil(maximizingPlayer);
            // ✨ RESTORE before returning
            game.setBoard(rememberBoard);
            game.setColor(rememberColor);
            game.setCurrent(rememberCurrent);
            return result;
        }

        List<Move> pos = game.getPossibleMoves(!maximizingPlayer);

        if(pos == null || pos.isEmpty()){
            int result = maximizingPlayer ? 25 * 64 : -25 * 64;
            // ✨ RESTORE before returning
            game.setBoard(rememberBoard);
            game.setColor(rememberColor);
            game.setCurrent(rememberCurrent);
            return result;
        }

        // Note: Remove the state saving here since we already saved at the top
        // long rememberBoard = game.getBoard(); ← DELETE THIS
        // long rememberColor = game.getColor(); ← DELETE THIS
        // boolean rememberCurrent = game.isCurrent(); ← DELETE THIS

        if(maximizingPlayer){
            int maxEval = Integer.MIN_VALUE;
            for(Move move : pos){
                game.setBoard(rememberBoard);
                game.setColor(rememberColor);
                game.setCurrent(rememberCurrent);
                // Need to re-apply the current move since we're resetting to the state BEFORE it
                game.makeMove(maximizingPlayer, m.x, m.y);

                int score = calculatePositionScore(move);
                int eval = minMax(move, depth-1, false, alpha, beta) - score;
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);

                if(beta <= alpha) break;
            }
            // ✨ RESTORE before returning
            game.setBoard(rememberBoard);
            game.setColor(rememberColor);
            game.setCurrent(rememberCurrent);
            return maxEval;

        } else {
            int minEval = Integer.MAX_VALUE;
            for(Move move : pos){
                game.setBoard(rememberBoard);
                game.setColor(rememberColor);
                game.setCurrent(rememberCurrent);
                // Need to re-apply the current move since we're resetting to the state BEFORE it
                game.makeMove(maximizingPlayer, m.x, m.y);

                int score = calculatePositionScore(move);
                int eval = minMax(move, depth-1, true, alpha, beta) + score;
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);

                if(beta <= alpha) break;
            }
            // ✨ RESTORE before returning
            game.setBoard(rememberBoard);
            game.setColor(rememberColor);
            game.setCurrent(rememberCurrent);
            return minEval;
        }
    }



    //makes a score from the player Mobility
    public int evalMobil(boolean enemy){
        int moveCount = Long.bitCount(game.getBoard());
        int numberscore = 0;
        if(!enemy){
            numberscore = moveCount * Long.bitCount(game.getWhite());
        }else{
            numberscore = moveCount * Long.bitCount(game.getColor());
        }

        return   (64 - moveCount) * (-Long.bitCount(game.getPossibleMovesLong(enemy))) - numberscore;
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
}
