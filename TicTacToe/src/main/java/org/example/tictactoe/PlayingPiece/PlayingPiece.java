package org.example.tictactoe.PlayingPiece;

import org.example.tictactoe.enums.PieceType;

public class PlayingPiece {
    PieceType piecetype;
    public PlayingPiece(PieceType piecetype) {
        this.piecetype = piecetype;
    }
    public PieceType getPiecetype() {
        return piecetype;
    }
}
