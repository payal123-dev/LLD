package org.example.tictactoe.Entity;

import org.example.tictactoe.PlayingPiece.Pair;
import org.example.tictactoe.PlayingPiece.PlayingPiece;

import java.util.ArrayList;
import java.util.List;

public class Board {
    int size;
    PlayingPiece ticTacToeBoard[][];

    public Board(int size) {
        this.size = size;
        ticTacToeBoard=new PlayingPiece[size][size];
    }

    public PlayingPiece[][] getTicTacToeBoard() {
        return ticTacToeBoard;
    }

    public boolean addPiece(int row,int col,PlayingPiece playingPiece)
    {
        if(ticTacToeBoard[row][col]!=null)
                return false;
        ticTacToeBoard[row][col]=playingPiece;
        return true;
    }

    public List<Pair<Integer,Integer>> getFreeCells()
    {
        List<Pair<Integer,Integer>> freeCells=new ArrayList<>();
        for(int i=0;i<ticTacToeBoard.length;i++)
        {
            for(int j=0;j<ticTacToeBoard.length;j++)
            {
                if(ticTacToeBoard[i][j]==null)
                    freeCells.add(new Pair(i,j));
            }
        }

        return freeCells;
    }

    public void printBoard() {
        for(int i=0;i<ticTacToeBoard.length;i++)
        {
            for(int j=0;j<ticTacToeBoard[0].length;j++) {
                if (ticTacToeBoard[i][j] != null)
                    System.out.print(ticTacToeBoard[i][j].getPiecetype().name() + " ");
                else
                    System.out.print(" ");
                System.out.print("|");
            }
            System.out.println();
        }
    }
}
