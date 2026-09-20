package abstraction_interface.assignment_problems;

public abstract class ArtPiece {
    private static int nextPieceNumber = 1000;
    private final String pieceId;

    protected ArtPiece() {
        pieceId = "ART-" + (++nextPieceNumber);
    }

    public abstract String describe();

    public String getPieceId() {
        return pieceId;
    }
}