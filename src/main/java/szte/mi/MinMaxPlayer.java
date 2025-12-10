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

        System.out.println("games current beginn: " + game.isCurrent());
        System.out.println("blackgame: " + blackgame);

        List<Move> pos = game.getPossibleMoves(blackgame);

//        System.out.println("What i think is legal:");
//        Othello.printMoves(pos);
//        System.out.println("What i think the game looks like:");
//        System.out.println(game.toString() + "\n");

        if(pos != null && !pos.isEmpty()) {
            int[] eval = new int[pos.size()];
            long rememberBoard = game.getBoard();
            long rememberColor = game.getColor();
            boolean rememberCurrent = game.isCurrent();
            for (int i = 0; i < pos.size(); i++){
                //benefit for corners punishment for adjacent
                int score = 0;
                if(pos.get(i).x == 0 && pos.get(i).y == 0 || pos.get(i).x == 0 && pos.get(i).y == 7
                        || pos.get(i).x == 7 && pos.get(i).y == 0 || pos.get(i).x == 7 && pos.get(i).y == 7){
                    score = cornerScore;
                }
                if (pos.get(i).x == 1 && pos.get(i).y == 0 || pos.get(i).x == 0 && pos.get(i).y == 1 ||
                        pos.get(i).x == 1 && pos.get(i).y == 1 || pos.get(i).x == 0 && pos.get(i).y == 6 ||
                        pos.get(i).x == 1 && pos.get(i).y == 6 ||pos.get(i).x == 1 && pos.get(i).y == 7 ||
                        pos.get(i).x == 6 && pos.get(i).y == 0 || pos.get(i).x == 6 && pos.get(i).y == 1 ||
                        pos.get(i).x == 7 && pos.get(i).y == 1 ||pos.get(i).x == 6 && pos.get(i).y == 7 ||
                        pos.get(i).x == 7 && pos.get(i).y == 6 ||pos.get(i).x == 6 && pos.get(i).y == 6 ){
                    score = nearScore;
                }

                eval[i]= minMax(pos.get(i),4,blackgame) + score;

                //resets
                game.setBoard(rememberBoard);
                game.setColor(rememberColor);
                game.setCurrent(rememberCurrent);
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
            game.makeMove(blackgame,pos.get(maxIndex).x,pos.get(maxIndex).y);
            return pos.get(maxIndex);

        //when there is no move
        } else {
            game.setCurrent(!game.isCurrent());
            return null;
        }
    }

    //minMax algorithm giving a score depending on the eval function
    public int minMax(Move m, int depth, boolean maximizingPlayer){
        game.makeMove(maximizingPlayer,m.x,m.y);
        if(depth <= 0 || game.gameStatus() != GameStatus.RUNNING){

            //use different eval method here for different results
            return evalMobil(!maximizingPlayer);
        } else {
            if(!maximizingPlayer){
                //get the moves
                List<Move> pos = game.getPossibleMoves(!maximizingPlayer);

                //if there are no possible moves it is great
                if(pos == null || pos.isEmpty()){
                    return 25 * 64;
                }

                // makes reset to previous step possible
                int[] eval = new int[pos.size()];
                long rememberBoard = game.getBoard();
                long rememberColor = game.getColor();
                boolean rememberCurrent = game.isCurrent();

                for(int i = 0; i < pos.size(); i++){

                    //resets
                    game.setBoard(rememberBoard);
                    game.setColor(rememberColor);
                    game.setCurrent(rememberCurrent);

                    //benefit for corners punishment for adjacent
                    int score = 0;
                    if(pos.get(i).x == 0 && pos.get(i).y == 0 || pos.get(i).x == 0 && pos.get(i).y == 7
                            || pos.get(i).x == 7 && pos.get(i).y == 0 || pos.get(i).x == 7 && pos.get(i).y == 7){
                        score = cornerScore;
                    }
                    if (pos.get(i).x == 1 && pos.get(i).y == 0 || pos.get(i).x == 0 && pos.get(i).y == 1 ||
                            pos.get(i).x == 1 && pos.get(i).y == 1 || pos.get(i).x == 0 && pos.get(i).y == 6 ||
                            pos.get(i).x == 1 && pos.get(i).y == 6 ||pos.get(i).x == 1 && pos.get(i).y == 7 ||
                            pos.get(i).x == 6 && pos.get(i).y == 0 || pos.get(i).x == 6 && pos.get(i).y == 1 ||
                            pos.get(i).x == 7 && pos.get(i).y == 1 ||pos.get(i).x == 6 && pos.get(i).y == 7 ||
                            pos.get(i).x == 7 && pos.get(i).y == 6 ||pos.get(i).x == 6 && pos.get(i).y == 6 ){
                        score = nearScore;
                    }

                    //recursion Step
                    eval[i]= minMax(pos.get(i),depth-1,!maximizingPlayer) + score;
                }

                //here max
                return max(eval);
            }


            else {
                //get the moves
                List<Move> pos = game.getPossibleMoves(!maximizingPlayer);

                //if there are no possible moves
                if(pos == null || pos.isEmpty()){
                    return -25;
                }

                // makes reset to previous step possible
                int[] eval = new int[pos.size()];
                long rememberBoard = game.getBoard();
                long rememberColor = game.getColor();
                boolean rememberCurrent = game.isCurrent();

                for(int i = 0; i < pos.size(); i++){

                    //resets
                    game.setBoard(rememberBoard);
                    game.setColor(rememberColor);
                    game.setCurrent(rememberCurrent);

                    //benefit for corners punishment for adjacent
                    int score = 0;
                    if(pos.get(i).x == 0 && pos.get(i).y == 0 || pos.get(i).x == 0 && pos.get(i).y == 7
                            || pos.get(i).x == 7 && pos.get(i).y == 0 || pos.get(i).x == 7 && pos.get(i).y == 7){
                        score = cornerScore;
                    }
                    if (pos.get(i).x == 1 && pos.get(i).y == 0 || pos.get(i).x == 0 && pos.get(i).y == 1 ||
                            pos.get(i).x == 1 && pos.get(i).y == 1 || pos.get(i).x == 0 && pos.get(i).y == 6 ||
                            pos.get(i).x == 1 && pos.get(i).y == 6 ||pos.get(i).x == 1 && pos.get(i).y == 7 ||
                            pos.get(i).x == 6 && pos.get(i).y == 0 || pos.get(i).x == 6 && pos.get(i).y == 1 ||
                            pos.get(i).x == 7 && pos.get(i).y == 1 ||pos.get(i).x == 6 && pos.get(i).y == 7 ||
                            pos.get(i).x == 7 && pos.get(i).y == 6 ||pos.get(i).x == 6 && pos.get(i).y == 6 ){
                        score = nearScore;
                    }

                    //recursion Step
                    eval[i]= minMax(pos.get(i),depth-1,!maximizingPlayer) - score;
                }

                //here min
                return min(eval);
            }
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
