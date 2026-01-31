package org.ChessGame;

import Entity.Cell;
import Entity.Position;
import Pieces.*;
import enums.Color;

public class Board {

    Cell cells[][];

    public Board()
    {
        cells=new Cell[8][8];
        for(int i=0;i<cells.length;i++)
        {
            for(int j=0;j<cells.length;j++)
            {
                cells[i][j]=new Cell(null,new Position(i,j));
            }
        }

        initPieces();
    }

    private void initPieces() {

        // Initialize white pieces
        cells[0][0].setPiece(new Rook(Color.WHITE));
        cells[0][1].setPiece(new Knight(Color.WHITE));
        cells[0][2].setPiece(new Bishop(Color.WHITE));
        cells[0][3].setPiece(new Queen(Color.WHITE));
        cells[0][4].setPiece(new King(Color.WHITE));
        cells[0][5].setPiece(new Bishop(Color.WHITE));
        cells[0][6].setPiece(new Knight(Color.WHITE));
        cells[0][7].setPiece(new Rook(Color.WHITE));

        // Initialize white pawns
        for (int i = 0; i < 8; i++) {
            cells[1][i].setPiece(new Pawn(Color.WHITE));
        }

        // Initialize black pieces
        cells[7][0].setPiece(new Rook(Color.BLACK));
        cells[7][1].setPiece(new Knight(Color.BLACK));
        cells[7][2].setPiece(new Bishop(Color.BLACK));
        cells[7][3].setPiece(new Queen(Color.BLACK));
        cells[7][4].setPiece(new King(Color.BLACK));
        cells[7][5].setPiece(new Bishop(Color.BLACK));
        cells[7][6].setPiece(new Knight(Color.BLACK));
        cells[7][7].setPiece(new Rook(Color.BLACK));

        // Initialize black pawns
        for (int i = 0; i < 8; i++) {
            cells[6][i].setPiece(new Pawn(Color.BLACK));
        }
    }

    public Cell[][] getCells() {
        return cells;
    }

    public Cell getCell(Position position)
    {
        int i = position.getRow();
        int j = position.getCol();
        if (i < 0 || i > 7 || j < 0 || j > 7) {
            System.out.println("[ERR] Index out of bound");
            System.exit(0); // end game
        }
        return cells[i][j];
    }
}
