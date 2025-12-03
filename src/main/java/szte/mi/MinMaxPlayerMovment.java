package szte.mi;

import de.lmu.bio.ifi.GameStatus;
import de.lmu.bio.ifi.Othello;
import szte.mi.Move;
import szte.mi.Player;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class MinMaxPlayerMovment implements Player {
    boolean blackgame; //true, if we are first to play so Black
    long time;
    Random rnd;
    Othello game;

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
        }

        List<Move> pos = game.getPossibleMoves(blackgame);
        if(!pos.isEmpty()) {
            Move rndMove = pos.get(rnd.nextInt(pos.size()));
            game.makeMove(blackgame, rndMove.x, rndMove.y);
            return rndMove;
        } else {
            return null;
        }
    }

    public int minMax(Move m, int depth, boolean maximizingPlayer){
        game.makeMove(maximizingPlayer,m.x,m.y);
        if(depth == 0 && game.gameStatus() != GameStatus.RUNNING){
            return evalMobil(maximizingPlayer);
        } else {
            List<Move> pos = game.getPossibleMoves(maximizingPlayer);
            int[] eval = new int[pos.size()];
            long rememberBoard = game.getBoard();
            long rememberColor = game.getColor();
            boolean rememberCurrent = game.isCurrent();

            for(int i = 0; i < pos.size(); i++){
                game.setBoard(rememberBoard);
                game.setColor(rememberColor);
                game.setCurrent(rememberCurrent);
                eval[i]= minMax(pos.get(i),depth-1,!maximizingPlayer);
            }
            return Arrays.stream(eval).max().orElseThrow();
        }
    }



    //makes a score from the player Mobility
    public int evalMobil(boolean enemy){
        return Long.bitCount(game.getPossibleMovesLong(enemy));
    }
}
