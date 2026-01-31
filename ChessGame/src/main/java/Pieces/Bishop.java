package Pieces;

import Entity.Cell;
import enums.Color;
import enums.PieceType;
import org.ChessGame.Board;

public class Bishop extends Piece{

    public Bishop(Color color)
    {
        super(color, PieceType.BISHOP);
    }

    @Override
    public boolean isValidMove(Board board, Cell start, Cell end) {
        if (start.equals(end)) return false;
        if (end.getPiece() != null && end.getPiece().getColour() == start.getPiece().getColour()) return false;

        int direction = this.getColour() == Color.WHITE ? 1 : -1;

        int rowDiff = Math.abs(end.getPosition().getRow() - start.getPosition().getRow());
        int colDiff = Math.abs(end.getPosition().getCol() - start.getPosition().getCol());

        if (rowDiff == colDiff && isPathClear(board, start, end)) {
            Piece targetPiece = board.getCell(end.getPosition()).getPiece();
            return targetPiece == null || targetPiece.getColour() != start.getPiece().getColour();
        }

        return false;
    }
}
