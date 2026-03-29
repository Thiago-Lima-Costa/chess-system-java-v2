package org.example.chess;

public enum PieceValue {
    PAWN(1),
    KNIGHT(3),
    BISHOP(3),
    ROOK(5),
    QUEEN(9),
    KING(99);

    private final int value;

    PieceValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
