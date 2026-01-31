package Pieces;

import Entity.Cell;
import Entity.Position;
import enums.Color;
import enums.PieceType;
import org.ChessGame.Board;

public abstract class Piece {

    private Color colour;
    private boolean isCaptured;
    private PieceType pieceType;

    public Piece(Color colour, PieceType rook) {
        this.colour=colour;
        this.pieceType=rook;
    }

    public Color getColour() {
        return colour;
    }

    public boolean isCaptured() {
        return isCaptured;
    }

    public PieceType getPieceType() {
        return pieceType;
    }

    public void setColour(Color colour) {
        this.colour = colour;
    }

    public void setCaptured(boolean captured) {
        isCaptured = captured;
    }

    public void setPieceType(PieceType pieceType) {
        this.pieceType = pieceType;
    }

    boolean isPathClear(Board board, Cell start, Cell end)
    {
        int rowDir = Integer.compare(end.getPosition().getRow() - start.getPosition().getRow(), 0);
        int colDir = Integer.compare(end.getPosition().getCol() - start.getPosition().getCol(), 0);

        int currentRow = start.getPosition().getRow() + rowDir;
        int currentCol = start.getPosition().getCol() + colDir;

        while(currentRow!=end.getPosition().getRow() || currentCol!=end.getPosition().getCol()) {
            if (board.getCell(new Position(currentRow, currentCol)).getPiece() != null)
                return false;
            currentRow += rowDir;
            currentCol += colDir;
        }

        return true;
    }

    public abstract boolean isValidMove(Board board, Cell start, Cell end);

    @Override
    public String toString() {
        String symbol="";
        switch (this.pieceType) {
            case KING : {
                symbol="k";
                break;
            }
            case QUEEN : {
                symbol="Q";
                break;
            }
            case ROOK :{
                symbol="R";
                break;
            }
            case BISHOP : {
                symbol="B";
                break;
            }
            case KNIGHT : {
                symbol="N";
                break;
            }
            case PAWN :
            {
                symbol="P";
                break;
            }
        };
        return this.colour == colour.WHITE ? symbol : symbol.toLowerCase();
    }

}
