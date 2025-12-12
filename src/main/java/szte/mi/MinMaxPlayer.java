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
    int cornerScore = -45 * 64;
    int nearScore = 50 * 64;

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
            game.setCurrent(!blackgame);
            game.makeMove(!blackgame, prevMove.x, prevMove.y);
        }
        game.setCurrent(blackgame);

        List<Move> pos = game.getPossibleMoves(blackgame);
        if(pos != null && !pos.isEmpty()) {
            int[] eval = new int[pos.size()];

            for (int i = 0; i < pos.size(); i++){
                if (Long.bitCount(game.getBoard()) >= 57) {
                    eval[i] = minMax(pos.get(i), 6, blackgame, Integer.MIN_VALUE, Integer.MAX_VALUE, game);
                } else {
                    eval[i] = minMax(pos.get(i), 4, blackgame, Integer.MIN_VALUE, Integer.MAX_VALUE, game);
                }
            }

            // filter out the best move
            int maxIndex = 0;
            for (int i = 0; i < eval.length; i++) {
                if (eval[i] > eval[maxIndex]) {
                    maxIndex = i;
                }
            }
            game.makeMove(blackgame, pos.get(maxIndex).x, pos.get(maxIndex).y);
            return pos.get(maxIndex);

        } else {
            return null;
        }
    }

    public int minMax(Move m, int depth, boolean currentPlayer, int alpha, int beta, Othello f){
        Othello futerMove = f.copyConst();
        futerMove.makeMove(currentPlayer, m.x, m.y);

        if(depth <= 0 || futerMove.gameStatus() != GameStatus.RUNNING){
            return evaluate(futerMove, currentPlayer);
        }

        List<Move> pos = futerMove.getPossibleMoves(!currentPlayer);

        if(pos == null || pos.isEmpty()){
            return evaluate(futerMove, currentPlayer);
        }

        // After making currentPlayer's move, next moves are for !currentPlayer
        if(currentPlayer == blackgame) {
            // We just moved, opponent's turn next - MINIMIZE from our perspective
            int minEval = Integer.MAX_VALUE;
            for (Move move : pos) {
                int eval = minMax(move, depth-1, !currentPlayer, alpha, beta, futerMove);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if(beta <= alpha) break;
            }
            return minEval;

        } else {
            // Opponent just moved, our turn next - MAXIMIZE
            int maxEval = Integer.MIN_VALUE;
            for (Move move : pos) {
                int eval = minMax(move, depth-1, !currentPlayer, alpha, beta, futerMove);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if(beta <= alpha) break;
            }
            return maxEval;
        }
    }

    private int evaluate(Othello board, boolean whoJustMoved) {
        int score = 0;

        // AI's pieces based on what color we are
        long myPieces = blackgame ? board.getColor() : board.getWhite();
        long oppPieces = blackgame ? board.getWhite() : board.getColor();

        // Score all positions
        for(int x = 0; x < 8; x++) {
            for(int y = 0; y < 8; y++) {
                long pos = 1L << (x * 8 + y);
                int value = getPositionValue(x, y, myPieces, oppPieces);

                if((myPieces & pos) != 0) {
                    score += value;
                } else if((oppPieces & pos) != 0) {
                    score -= value;
                }
            }
        }

        // Mobility
        int myMoves = Long.bitCount(board.getPossibleMovesLong(blackgame));
        int oppMoves = Long.bitCount(board.getPossibleMovesLong(!blackgame));
        score += (myMoves - oppMoves) * 3;

        return score;
    }

    private int getPositionValue(int x, int y, long myPieces, long oppPieces) {
        // Corners - extremely valuable
        if ((x == 0 && y == 0) || (x == 0 && y == 7) ||
                (x == 7 && y == 0) || (x == 7 && y == 7)) {
            return 200;
        }

        // X-squares - check if adjacent corner is taken
        if (x == 1 && y == 1) {
            long corner = 1L << (0 * 8 + 0);
            if ((myPieces & corner) != 0) return 5;
            if ((oppPieces & corner) != 0) return -5;
            return -80;
        }
        if (x == 1 && y == 6) {
            long corner = 1L << (0 * 8 + 7);
            if ((myPieces & corner) != 0) return 5;
            if ((oppPieces & corner) != 0) return -5;
            return -80;
        }
        if (x == 6 && y == 1) {
            long corner = 1L << (7 * 8 + 0);
            if ((myPieces & corner) != 0) return 5;
            if ((oppPieces & corner) != 0) return -5;
            return -80;
        }
        if (x == 6 && y == 6) {
            long corner = 1L << (7 * 8 + 7);
            if ((myPieces & corner) != 0) return 5;
            if ((oppPieces & corner) != 0) return -5;
            return -80;
        }

        // C-squares - check if adjacent corner is taken
        if ((x == 1 && y == 0) || (x == 0 && y == 1)) {
            long corner = 1L << (0 * 8 + 0);
            if ((myPieces & corner) != 0) return 10;
            if ((oppPieces & corner) != 0) return -10;
            return -40;
        }
        if ((x == 0 && y == 6) || (x == 1 && y == 7)) {
            long corner = 1L << (0 * 8 + 7);
            if ((myPieces & corner) != 0) return 10;
            if ((oppPieces & corner) != 0) return -10;
            return -40;
        }
        if ((x == 6 && y == 0) || (x == 7 && y == 1)) {
            long corner = 1L << (7 * 8 + 0);
            if ((myPieces & corner) != 0) return 10;
            if ((oppPieces & corner) != 0) return -10;
            return -40;
        }
        if ((x == 6 && y == 7) || (x == 7 && y == 6)) {
            long corner = 1L << (7 * 8 + 7);
            if ((myPieces & corner) != 0) return 10;
            if ((oppPieces & corner) != 0) return -10;
            return -40;
        }

        // Edges
        if (x == 0 || x == 7 || y == 0 || y == 7) {
            return 15;
        }

        return 0;
    }
}