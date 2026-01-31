package Pieces;

import Entity.Cell;
import enums.Color;
import enums.PieceType;
import org.ChessGame.Board;

public class Knight extends Piece{

    public Knight(Color color)
    {
        super(color, PieceType.KNIGHT);
    }

    @Override
    public boolean isValidMove(Board board, Cell start, Cell end) {
        if (start.equals(end)) return false;

        if(end.getPiece()!=null && end.getPiece().getColour()==start.getPiece().getColour())
            return false;

        int rowDiff = Math.abs(end.getPosition().getRow() - start.getPosition().getRow());
        int colDiff = Math.abs(end.getPosition().getCol() - start.getPosition().getCol());

        if((rowDiff==2 && colDiff==1) || (colDiff==2 && rowDiff==1))
        {
            Piece targetPiece=board.getCell(end.getPosition()).getPiece();
            return targetPiece==null || targetPiece.getColour()!=start.getPiece().getColour();
        }
            return false;
    }
}
