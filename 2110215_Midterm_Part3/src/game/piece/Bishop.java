package game.piece;

import game.position.Position;
import game.board.Board;

public class Bishop extends Piece {
	public Bishop(boolean isWhite, Position pos, Board board) {
		super(isWhite, pos, board);
	}
	
	public Object deepCopy() {
		Bishop bishop =  new Bishop(this.white, this.position, this.board);
		if (this.isMoved()) {
			bishop.setMoved(true);
		}
		return bishop;
	}
}
