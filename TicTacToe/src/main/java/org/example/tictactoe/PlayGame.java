package org.example.tictactoe;

import org.example.tictactoe.Game.TicToeGame;
import org.example.tictactoe.enums.GameStatus;

public class PlayGame {
    public static void main(String[] args) {
        System.out.println("\n===>>> TicTacToe Game\n");
        TicToeGame ticToeGame=new TicToeGame();
        ticToeGame.initializeBoard();
        GameStatus gameStatus=ticToeGame.startGame();
        System.out.print("\n===>>> GAME OVER: ");
        switch(gameStatus)
        {
            case WIN:
                System.out.print(ticToeGame.getWinner().getPlayerName() + " won the game");
                break;
            case DRAW:
                System.out.print("Its a draw");
                break;
            default:
                System.out.print(" Game Ends");
                break;
        }

    }
}