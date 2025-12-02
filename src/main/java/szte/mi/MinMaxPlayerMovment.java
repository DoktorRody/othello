package szte.mi;

import de.lmu.bio.ifi.Othello;
import szte.mi.Move;
import szte.mi.Player;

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

    //makes a score from the player Mobility
    public int evalMobil(long move){
        Othello lookAhead = game.copyConst();
        lookAhead.makeMove()
        return 0;
    }
}
