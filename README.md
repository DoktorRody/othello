# Othello
Implements the game Othello in java as a university task. This includes the game logic, a GUI and bots to play against.
It is a larger object-oriented application demonstrating the implementation of basic machine learning (Minimax algorithm).
## Game Logic
The gamelogic is done with bitvectors, to efficiently store and operate moves that are being made,
and improve the maximum depth.
## Graphical User Interface
The GUI uses javafx and buttons to show the game state, and let you interact with it,
and then automatically updates the game state according to the bots move. Also there are debug features with the terminal.

## AI / Bot
The bot analyzes the possible following moves to a depth of 7 and then play the one, that give it the most value
especially minimizing the opponent's possible moves, getting corners, and maximizing own pieces on the board.
### Project status: Completed (if applicable).
