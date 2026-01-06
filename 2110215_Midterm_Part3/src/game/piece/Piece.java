package game.piece;

import java.util.Set;

import game.board.Board;
import game.position.Position;
import game.util.Movement;

public class Piece {
	protected boolean white;
	protected boolean moved;
	protected Position position;
	protected Board board;
	
	public Piece(boolean white, Position position, Board board) {
		this.white = white;
		this.position = position;
		this.board = board;
		board.placePiece(this, position);
	}
	
	public Set<Position> getLegalMove() {
		Movement movement = new Movement(position, board);
		movement.getMovePositions(this);
		return movement.getMoves();
	}
	
	public Object deepCopy() {
		int row = position.getRow();
		int col = position.getCol();
		return new Piece(white, new Position(row, col), board);
	}
	
	@Override
	public String toString() {
		String class_name = this.getClass().getSimpleName();
		int row = position.getRow();
		int col = position.getCol();
		return (class_name + " --> " + row + ":" + col);
	}
	
	public void moveHandle(Position to) {
		this.hadMoved();
		this.setPosition(to);
	}
	
	public boolean hadMoved() {
		this.moved = true;
		return true;
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null){
			return false;
		}
		if (o instanceof Piece) {
			Piece other = (Piece) o;
			return  (this.white == other.white) &&
					(this.moved == other.moved) &&
					(this.position.equals(other.position)) &&
					(this.board.equals(other.board));
		}
		else {
			return false;
		}
		
	}

	public boolean isWhite() {
		return white;
	}

	public void setWhite(boolean white) {
		this.white = white;
	}

	public boolean isMoved() {
		return moved;
	}

	public void setMoved(boolean moved) {
		this.moved = moved;
	}

	public Position getPosition() {
		return position;
	}

	public void setPosition(Position position) {
		this.position = position;
	}

	public Board getBoard() {
		return board;
	}

	public void setBoard(Board board) {
		this.board = board;
	}
	
	
}
