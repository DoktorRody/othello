package de.lmu.bio.ifi;

import de.lmu.bio.ifi.GameStatus;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;


import de.lmu.bio.ifi.Othello;
import szte.mi.MinMaxPlayerMovment;
import szte.mi.Move;
import szte.mi.Player;
import szte.mi.RandomAi;

import javax.swing.*;
import java.util.Random;

//recycles parts of the TicTacToe sample solution
public class GUI extends Application implements EventHandler<ActionEvent> {
    Othello game = new Othello();
    int bSize = 60;
    private Label statusLabel;
    boolean player = true;
    Player ai = new MinMaxPlayerMovment();

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage window) {
        //starting the window and the game
        window.setTitle("Othello");

        //buttons winner and loser and stuff
        GridPane layout = new GridPane();
        Button restart = new Button("\nrestart?");
        restart.setPrefSize(900, 900);
        restart.setVisible(false);
        layout.add(restart, 0, 0);
        StackPane root = new StackPane();
        root.getChildren().addAll(layout, restart);

        //create the buttons
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                OTHButton button = new OTHButton(r, c, layout);
                button.setOnAction(this);
                button.setStyle("-fx-font-size: 22px;");
                layout.add(button, c, r);
            }
        }

        statusLabel = new Label("Status: " + game.gameStatus());
        layout.add(statusLabel, 0, 4, 3, 1);

        //init ai
        ai.init(1,50000,new Random());
        //make scene
        init(layout, game, player);
        window.setScene(new Scene(root, 500, 500));
        window.show();
    }


    public void handle(ActionEvent e) {
        //only handle the click when the game is still running
        if (game.gameStatus() == GameStatus.RUNNING)
            //check if the GUI element that was clicked/receives the event is really a TTTButton
            if (e.getSource() instanceof OTHButton)
                //cast the source of the event to TTTButton and call the clicked method
                ((OTHButton) e.getSource()).clicked();
    }

    //initiate the board, maybe also used to overdraw stuff
    public static void init(GridPane layout, Othello game, boolean player) {
        String b = Othello.getBinary(game.board);
        String c = Othello.getBinary(game.color);
        int i = 0;
        long posMov = game.getPossibleMovesLong(player);

        for (Node node : layout.getChildren()) {
            i++;
            //ugly solution to avoid my reset Button
            if (i > 64) {
                break;
            }
            //shows the possible moves
            if (game.andPos(posMov, ((OTHButton) node).c, ((OTHButton) node).r) != 0L) {
                ((OTHButton) node).setText("☜");
            } else {
                //check where the Buttons are set already
                if (game.andPos(game.board, ((OTHButton) node).c, ((OTHButton) node).r) != 0L) {
                    if (game.andPos(game.color, ((OTHButton) node).c, ((OTHButton) node).r) != 0L) {
                        ((OTHButton) node).setText("⚫");
                        //⬤
                    } else {
                        ((OTHButton) node).setText("⬜");
                        //
                    }
                } else {
                    ((OTHButton) node).setText("");
                }
            }
        }
    }

    //helping method
    public static Button getButtonAt(GridPane layout, int col, int row) {
        for (Node node : layout.getChildren()) {
            int c = GridPane.getColumnIndex(node);
            int r = GridPane.getRowIndex(node);
            if (c == col && r == row) {
                return (Button) node;
            }
        }
        return null;
    }

    class OTHButton extends Button {
        private int r;    //row (y) coordinate of the button
        private int c;    //column (x) coordinate of the button
        GridPane layout;

        public OTHButton(int r, int c, GridPane layout) {
            super();
            this.r = r;
            this.c = c;
            this.layout = layout;
            setPrefSize(bSize, bSize);
        }

        //game logik
        public void clicked() {
            Move m = new Move(this.c, this.r);
            if (game.makeMove(game.current, m.x, m.y)) {
                //human move
                statusLabel.setText("Status: " + game.gameStatus());
                //remove ActionListener after it was clicked once -> further clicks have no effect
                this.setOnAction(null);
                player = !player;
                System.out.println("Players Turn");
                System.out.println(game.toString());


                //ai move
                Move aiM = ai.nextMove(m,50000,50000);
                System.out.println();

                if(aiM != null && game.makeMove(game.current, aiM.x, aiM.y)) {
                    player = !player;
                    statusLabel.setText("Status: " + game.gameStatus());
                    System.out.println("Ais Turn");
                    System.out.println(game.toString());
                }
                else {
                    System.out.println("no ai moves");
                    player = !player;
                }
                init(layout, game, player);


                //if human has no moves left repeat Ais moves
                while (game.getPossibleMovesLong(player) == 0){
                    System.out.println("hier");
                    player = !player;
                    System.out.println("no human moves");

                    if(aiM != null && game.makeMove(game.current, aiM.x, aiM.y)) {
                        player = !player;
                        statusLabel.setText("Status: " + game.gameStatus());
                        System.out.println("Ais Turn");
                        System.out.println(game.toString());
                    }
                    else {
                        System.out.println("NO MOVES LEFT");
                        statusLabel.setText("Status: DRAW");
                    }
                    init(layout, game, player);
                }
            }
        }
    }
}