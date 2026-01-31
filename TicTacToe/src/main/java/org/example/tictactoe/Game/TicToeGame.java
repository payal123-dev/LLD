package org.example.tictactoe.Game;

import org.example.tictactoe.Entity.Board;
import org.example.tictactoe.Entity.Player;
import org.example.tictactoe.PlayingPiece.Pair;
import org.example.tictactoe.PlayingPiece.PlayingPiece;
import org.example.tictactoe.PlayingPiece.PlayingPieceX;
import org.example.tictactoe.PlayingPiece.PlayingPieceY;
import org.example.tictactoe.enums.GameStatus;
import org.example.tictactoe.enums.PieceType;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class TicToeGame {

    Board board;
    Deque<Player> playersQueue;
    Player winner;

    public void initializeBoard()
    {
        board=new Board(3);
        playersQueue=new LinkedList<>();
        Player player1=new Player(new PlayingPieceX(PieceType.X),"player1");
        Player player2=new Player(new PlayingPieceY(PieceType.O),"player2");
        playersQueue.add(player1);
        playersQueue.add(player2);

    }

    public Board getBoard() {
        return board;
    }

    public Deque<Player> getPlayersQueue() {
        return playersQueue;
    }

    public Player getWinner() {
        return winner;
    }

    public GameStatus startGame()
    {
        boolean noWinner=false;
        while(!noWinner)
        {
            Player player=playersQueue.remove();
            board.printBoard();
            List<Pair<Integer, Integer>> freeSpaces = board.getFreeCells();
            if (freeSpaces.isEmpty()) {
                noWinner = false;
                continue;
            }

            System.out.print("Player: " + player.getPlayerName() + " - Please enter [row, column]: ");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String values[]=s.split(",");
            int inputRow=Integer.valueOf(values[0]);
            int inputColumn=Integer.valueOf(values[1]);

            boolean validMove = board.addPiece(inputRow,inputColumn,player.getPlayingPiece());
            if (!validMove) {
                // Invalid Move: Player can not insert the piece into this cell, player has to choose another cell
                System.out.println("Incorrect position chosen, try again!");
                playersQueue.addFirst(player); // Add the player back to the queue(in the front)
                continue;
            }
            playersQueue.addLast(player);
            boolean isWinner = checkForWinner(inputRow, inputColumn, player.getPlayingPiece().getPiecetype());
            if(isWinner)
            {
                board.printBoard();
                winner=player;
                return GameStatus.WIN;
            }
        }

        return GameStatus.DRAW;
    }

    public boolean checkForWinner(int inputRow, int inputColumn, PieceType piecetype) {

        PlayingPiece[][] boardGame=board.getTicTacToeBoard();
        boolean rowMatch = true;
        boolean columnMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        for(int i=0;i<boardGame[0].length;i++)
        {
            if(boardGame[inputRow][i]==null || boardGame[inputRow][i].getPiecetype()!=piecetype)
            {
                rowMatch=false;
                break;
            }
        }

        for(int i=0;i<boardGame[0].length;i++)
        {
            if(boardGame[i][inputColumn]==null || boardGame[i][inputColumn].getPiecetype()!=piecetype)
            {
                columnMatch=false;
                break;
            }
        }

        for(int i=0,j=0;i<boardGame[0].length;i++,j++)
        {
            if(boardGame[i][j]==null || boardGame[i][j].getPiecetype()!=piecetype)
            {
                diagonalMatch=false;
                break;
            }

        }

        for(int i=0,j=boardGame[0].length-1;j>=0;i++,j--)
        {
            if(boardGame[i][j]==null || boardGame[i][j].getPiecetype()!=piecetype)
            {
                antiDiagonalMatch=false;
                break;
            }

        }

        return rowMatch || columnMatch || diagonalMatch || antiDiagonalMatch;
    }




}
