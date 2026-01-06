package game.piece;

import game.position.Position;
import game.board.Board;

public class Knight extends Piece {
	public Knight(boolean isWhite, Position pos, Board board) {
		super(isWhite, pos, board);
	}
	
	public Object deepCopy() {
		Knight knight = new Knight(this.white, this.position, this.board);
		if (this.isMoved()) {
			knight.setMoved(true);
		}
		return knight;
	}
}