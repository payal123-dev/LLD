package Entity;

import Pieces.Piece;

public class Move {

    private Player player;
    private Cell start;
    private Cell end;
    private Piece pieceMoved;
    private Piece pieceKilled;

    public Move(Player player, Cell start, Cell end) {
        this.player = player;
        this.start = start;
        this.end = end;
        this.pieceMoved = start.getPiece();
    }


    public Player getPlayer() {
        return player;
    }

    public Cell getStart() {
        return start;
    }

    public Cell getEnd() {
        return end;
    }

    public Piece getPieceMoved() {
        return pieceMoved;
    }

    public Piece getPieceKilled() {
        return pieceKilled;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setStart(Cell start) {
        this.start = start;
    }

    public void setEnd(Cell end) {
        this.end = end;
    }

    public void setPieceMoved(Piece pieceMoved) {
        this.pieceMoved = pieceMoved;
    }

    public void setPieceKilled(Piece pieceKilled) {
        this.pieceKilled = pieceKilled;
    }

    @Override
    public String toString() {
        return "Move [player=" + player + ", start=" + start + ", end=" + end + ", pieceMoved=" + pieceMoved + ", pieceKilled=" + pieceKilled + "]";
    }

}
