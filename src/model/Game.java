package model;

public abstract class Game {
	protected BoardCell[][] board;

	public Game(int maxRows, int maxCols) {
		board=new BoardCell[maxRows][maxCols];
		setBoardWithColor(BoardCell.EMPTY);
		
	}

	public int getMaxRows() {
		return board.length;
	}

	public int getMaxCols() {
		return board[0].length;
	}

	public void setBoardCell(int rowIndex, int colIndex, BoardCell boardCell) {
		board[rowIndex][colIndex]=boardCell;
	}

	public BoardCell getBoardCell(int rowIndex, int colIndex) {
		return board[rowIndex][colIndex];
	}

	public void setRowWithColor(int rowIndex, BoardCell cell) {
		for(int i=0;i<this.getMaxCols();i++) {
			board[rowIndex][i]=cell;
		}
	}

	public void setColWithColor(int colIndex, BoardCell cell) {
		for(int i=0;i<this.getMaxRows();i++) {
			board[i][colIndex]=cell;
		}
	}

	public void setBoardWithColor(BoardCell cell) {
		for(int row=0;row<this.getMaxRows();row++) {
			setRowWithColor(row,cell);
			
		}
	}

	public abstract boolean isGameOver();

	public abstract int getScore();

	public abstract void nextAnimationStep();

	public abstract void processCell(int rowIndex, int colIndex);
}
