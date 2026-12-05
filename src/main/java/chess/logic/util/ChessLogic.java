package chess.logic.util;

import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;

import chess.intel.strategy.Evaluation;
import chess.logic.ChessMove;
import chess.logic.ChessPiece;
import chess.logic.ChessPosition;
import chess.logic.CompressedPosition;
import chess.logic.util.condition.MoveFilter;
import chess.logic.util.condition.DisplacementCondition;

/**
 * Class with static functions to help with chess logic such as checks, legal moves, and checkmate.
 */
public class ChessLogic {
    
    public static boolean isLegalMove(ChessPosition position, ChessMove move) {
        
        int start = move.getStart();
        int end = move.getEnd();

        // cannot move from an empty square
        if (position.isEmpty(start)) {
            return false;
        }

        // cannot move if it is not your turn
        if (move.getColor() != position.colorToMove()) {
            //System.out.println("Piece does not match color to move.");
            return false;
        }

        // cannot move onto your own piece
        if (!position.isEmpty(end)) {
            if (move.getColor() == position.getPieceAt(end).getColor()) {
                return false;
            }
        }

        // must move according to the capabilities of each piece
        DisplacementCondition condition = (p, s, e) -> e == end;
        if (!searchVision(position, start, move.getPiece(), condition)) {
            return false;
        }

        // cannot put own king in check
        if (ChessLogic.isCheck(position.afterMove(move).passTurn())) {
            //System.out.println("Cannot put own king in check.");
            return false;
        }

        // cannot castle through or out of check, or capture by castling
        if (move.isKingsideCastle() && 
            (!position.isEmpty(move.getStart() + 2) || ChessLogic.isCheck(position) || ChessLogic.isCheck(position.afterAlteration(move.getStart(), move.getStart() + 1)))) {
            return false;
        }
        if (move.isQueensideCastle() && 
            (!position.isEmpty(move.getStart() - 2) || !position.isEmpty(move.getStart() - 1) || ChessLogic.isCheck(position) || ChessLogic.isCheck(position.afterAlteration(move.getStart(), move.getStart() - 1)))) {
            return false;
        }

        return true; // to do
    }

    /**
     * Returns true if the king of the color to move is under threat of being captured, and false otherwise.
     */
    public static boolean isCheck(ChessPosition position) {
        int kingLocation = position.findKing(position.colorToMove());

        if (kingLocation == -1) {
            return false;
        }

        ChessPiece[] opponentArmy = ChessPiece.getArmy(opponentOf(position.colorToMove()));

        // go through all possible piece types that could be checking the king and check to see if
        // a piece of that type can see the king.
        for (ChessPiece piece : opponentArmy) {
            if (piece.getType() == 'P') {
                // pawn movement is not symmetrical
                if (piece.getColor() == 'w') {
                    if (!GridMath.isOutOfBounds(kingLocation, kingLocation - 7) && piece.equals(position.getPieceAt(kingLocation - 7))) {
                        return true;
                    }
                    if (!GridMath.isOutOfBounds(kingLocation, kingLocation - 9) && piece.equals(position.getPieceAt(kingLocation - 9))) {
                        return true;
                    }
                } else {
                    if (!GridMath.isOutOfBounds(kingLocation, kingLocation + 7) && piece.equals(position.getPieceAt(kingLocation + 7))) {
                        return true;
                    }
                    if (!GridMath.isOutOfBounds(kingLocation, kingLocation + 9) && piece.equals(position.getPieceAt(kingLocation + 9))) {
                        return true;
                    }
                }
            } else {
                
                DisplacementCondition condition = (p, s, e) -> piece.equals(p.getPieceAt(e));
                
                if (searchVision(position, kingLocation, piece, condition)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean isIrreversible(ChessMove move) {
        return move.getPieceType() == 'P' || move.isCapture() || move.isKingsideCastle() || move.isQueensideCastle();
    }

    public static boolean isCheckmate(ChessPosition position) {
        return ChessLogic.isCheck(position) && !ChessLogic.canMove(position);
    }

    public static boolean isStalemate(ChessPosition position) {
        return !ChessLogic.isCheck(position) && !ChessLogic.canMove(position);
    }

    public static boolean isEnPassant(ChessPosition position, ChessMove move) {
        return move.getPieceType() == 'P' && move.getEnd() == position.getEnPassantOpportunity();
    }

    public static boolean isPromotion(ChessMove move) {
        return move.getPieceType() == 'P' && (GridMath.getRank(move.getEnd()) == 8 || GridMath.getRank(move.getEnd()) == 1);
    }

    public static boolean isKingsideCastle(ChessPosition position, ChessMove move) {
        return move.getPieceType() == 'K' && position.hasCastlingRights(move.getColor(), 'K') && 
               move.getEnd() == ChessPosition.getCastlingDestination(move.getColor(), 'K');
    }

    public static boolean isQueensideCastle(ChessPosition position, ChessMove move) {
        return move.getPieceType() == 'K' && position.hasCastlingRights(move.getColor(), 'Q') &&
               move.getEnd() == ChessPosition.getCastlingDestination(move.getColor(), 'Q');
    }

    public static boolean isRepeat(ChessPosition position) {
        ArrayList<CompressedPosition> reachedPositions = position.getReachedPositions();
        for (CompressedPosition compressedPosition : reachedPositions) {
            if (compressedPosition.equals(position.getCompressedPosition())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isThreefoldRepetition(ChessPosition position) {
        ArrayList<CompressedPosition> reachedPositions = position.getReachedPositions();
        int count = 1;
        for (CompressedPosition compressedPosition : reachedPositions) {
            if (compressedPosition.equals(position.getCompressedPosition())) {
                if (++count == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isFiftyMoveRule(ChessPosition position) {
        return position.getReachedPositions().size() >= 100 && position.colorToMove() == 'w';
    }

    public static boolean isInsufficientMaterial(ChessPosition position) {
        if (ChessLogic.containsPawn(position)) {
            return false;
        }

        long[][] piecePlacements = position.getCompressedPosition().getPiecePlacements();
        if (piecePlacements[CompressedPosition.ROOK][CompressedPosition.WHITE] + piecePlacements[CompressedPosition.ROOK][CompressedPosition.BLACK] != 0) {
            return false;
        }
        if (piecePlacements[CompressedPosition.QUEEN][CompressedPosition.WHITE] + piecePlacements[CompressedPosition.QUEEN][CompressedPosition.BLACK] != 0) {
            return false;
        }

        int wKnightCount = 0;
        int bKnightCount = 0;
        int wLightBishopCount = 0;
        int wDarkBishopCount = 0;
        int bLightBishopCount = 0;
        int bDarkBishopCount = 0;

        for(int i = 0; i < 64; i++) {
            ChessPiece piece = position.getPieceAt(i);
            if (piece != null) {
                if (piece.getType() == 'N') {
                    if (piece.getColor() == 'w') {
                        if (wLightBishopCount + wDarkBishopCount > 0) {
                            return false;
                        }
                        if (++wKnightCount == 3) {
                            return false;
                        }
                    } else {
                        if (bLightBishopCount + bDarkBishopCount > 0) {
                            return false;
                        }
                        if (++bKnightCount == 3) {
                            return false;
                        }
                    }
                } else if (piece.getType() == 'B') {
                    if (piece.getColor() == 'w') {
                        if (wKnightCount > 0) {
                            return false;
                        }
                        if ((GridMath.getFile(i) + GridMath.getRank(i)) % 2 == 0) {
                            if (wLightBishopCount > 0) {
                                return false;
                            }
                            wDarkBishopCount++;
                        } else {
                            if (wDarkBishopCount > 0) {
                                return false;
                            }
                            wLightBishopCount++;
                        }
                    } else {
                        if (bKnightCount > 0) {
                            return false;
                        }
                        if ((GridMath.getFile(i) + GridMath.getRank(i)) % 2 == 0) {
                            if (bLightBishopCount > 0) {
                                return false;
                            }
                            bDarkBishopCount++;
                        } else {
                            if (bDarkBishopCount > 0) {
                                return false;
                            }
                            bLightBishopCount++;
                        }
                    }
                }
            }
        }

        return true;
    }

    public static boolean containsPawn(ChessPosition position) {
        for (int i = 8; i < 56; i++) {
            ChessPiece piece = position.getPieceAt(i);
            if (piece != null && piece.getType() == 'P') {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the first location of a specified piece type/color.
     * @param position The position to test.
     * @return the first location of the piece if the piece is on the board, and -1 otherwise.
     */
    public static int findMatchingPiece(ChessPosition position, char pieceType, char pieceColor) {
        for (int i = 0; i < 64; i++) {
            ChessPiece piece = position.getPieceAt(i);
            if (piece != null && piece.getType() == pieceType && piece.getColor() == pieceColor) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns the first location of a specified piece type.
     * @param position The position to test.
     * @return the first location of the piece if the piece is on the board, and -1 otherwise.
     */
    public static int findMatchingPiece(ChessPosition position, char pieceType) {
        for (int i = 0; i < 64; i++) {
            ChessPiece piece = position.getPieceAt(i);
            if (piece != null && piece.getType() == pieceType) {
                return i;
            }
        }
        return -1;
    }

    public static char opponentOf(char color) {
        if (color == 'w') {
            return 'b';
        } else {
            return 'w';
        }
    }

    public static int colorToInt(char color) {
        if (color == 'w') {
            return 1;
        } else {
            return -1;
        }
    }

    public static Set<Integer> coverage(int origin, int[][] movement) {
        Set<Integer> coverage = new HashSet<>();
        
        for (int[] line : movement) {

            int previous = origin;
            boolean outOfBounds = false;

            for (int displacement : line) {
                if (displacement != 0 && !outOfBounds) {
                    if (GridMath.isOutOfBounds(previous, origin + displacement)) {
                        outOfBounds = true;
                    } else {
                        coverage.add(origin + displacement);
                    }
                    previous = origin + displacement;
                }
            }
        }

        return coverage;

    }

    /**
     * Searches the vision of a piece at a given location in a given context for a visible square that matches a specified
     * condition.
     * @param origin
     * @param piece
     * @param condition implements chess.logic.util.DisplacementCondition.
     * @return true if a square matching the condition was found, false otherwise.
     */
    private static boolean searchVision(ChessPosition position, int origin, ChessPiece piece, DisplacementCondition condition) {
        
        boolean success = false;
        
        for (int[] line : piece.getMovement(position, origin)) {
            if (!success) {

                int previous = origin;
                boolean pieceOnLine = false;
                boolean outOfBounds = false;

                for (int displacement : line) {
                    if (displacement != 0 && !success && !outOfBounds && !pieceOnLine) {
                        if (GridMath.isOutOfBounds(previous, origin + displacement)) {
                            outOfBounds = true;
                        } else {
                            if (condition.test(position, origin, origin + displacement)) {
                                success = true;
                            }
                            if (!position.isEmpty(origin + displacement)) {
                                pieceOnLine = true;
                            }
                        }
                        previous = origin + displacement;
                    }
                }
            }
        }

        return success;
    }

    /**
     * Determines all of the legal moves in a given position and returns an ArrayList of ChessMoves
     * representing those moves.
     * @param position the context of the moves
     * @param filter filter for certain moves only.
     * @return An ArrayList of all of the legal moves in the position.
     */
    public static ArrayList<ChessMove> generateLegalMoves(ChessPosition position, MoveFilter filter) {
        //System.out.println("Generating legal moves...");

        ArrayList<ChessMove> moves = new ArrayList<ChessMove>();
        char colorToMove = position.colorToMove();

        for (int i = 0; i < 64; i++) {
            ChessPiece piece = position.getPieceAt(i);
            if (piece != null && piece.getColor() == colorToMove) {

                for (int[] line : piece.getMovement(position, i)) {

                    int previous = i;
                    boolean pieceOnLine = false;
                    boolean outOfBounds = false;

                    for (int displacement : line) {

                        if (displacement != 0 && !outOfBounds && !pieceOnLine) {
                            if (GridMath.isOutOfBounds(previous, i + displacement)) {
                                outOfBounds = true;
                            } else {
                                ChessMove move = new ChessMove(position, i, i + displacement);
                                if (move.isLegal()) {
                                    if (move.isPromotion()) {
                                        for (char promotionType : ChessMove.PROMOTION_TYPES) {
                                            ChessMove promotion = new ChessMove(position, i, i + displacement, promotionType);
                                            if (filter.test(position, move)) {
                                                moves.add(promotion);
                                            }
                                        }
                                    } else {
                                        if (filter.test(position, move)) {
                                            moves.add(move);
                                        }
                                    }
                                }
                                if (!position.isEmpty(i + displacement)) {
                                    pieceOnLine = true;
                                }
                            }
                            previous = i + displacement;
                        }
                    }
                }
            }
        }

        //System.out.println("Found " + moves.size() + " legal moves.");

        return moves;
    }

    /**
     * Generate legal moves with no filter
     */
    public static ArrayList<ChessMove> generateLegalMoves(ChessPosition position) {
        return generateLegalMoves(position, (p, m) -> true);
    }

    public static boolean canMove(ChessPosition position) {

        char colorToMove = position.colorToMove();
        
        for (int i = 0; i < 64; i++) {
            ChessPiece piece = position.getPieceAt(i);
            if (piece != null && piece.getColor() == colorToMove) {
                for (int[] line : piece.getMovement(position, i)) {

                    int previous = i;
                    boolean pieceOnLine = false;
                    boolean outOfBounds = false;

                    for (int displacement : line) {

                        if (displacement != 0 && !outOfBounds && !pieceOnLine) {
                            if (GridMath.isOutOfBounds(previous, i + displacement)) {
                                outOfBounds = true;
                            } else {
                                ChessMove move = new ChessMove(position, i, i + displacement);
                                if (move.isLegal()) {
                                    return true;
                                }
                                if (!position.isEmpty(i + displacement)) {
                                    pieceOnLine = true;
                                }
                            }
                            previous = i + displacement;
                        }
                    }
                }
            }
        }

        return false;
    }

    public static Evaluation getBaseEvaluation(ChessPosition position) {
        if (isCheckmate(position)) {
            if (position.colorToMove() == 'w') {
                return Evaluation.CHECKMATE_FOR_BLACK;
            } else {
                return Evaluation.CHECKMATE_FOR_WHITE;
            }
        } else if (isStalemate(position) || isThreefoldRepetition(position) || isInsufficientMaterial(position)) {
            return Evaluation.DRAW;
        } else {
            return Evaluation.INCONCLUSIVE;
        }
    }
}
