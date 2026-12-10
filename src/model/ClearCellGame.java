package model;

import java.awt.Color;
import java.util.Random;

public class ClearCellGame extends Game {

	private int score;
	private int strategy;
	private Random random;

	public ClearCellGame(int maxRows, int maxCols, Random random, int strategy) {
		super(maxRows, maxCols);
		this.score=0;
		this.random=random;
		this.strategy=strategy;
	}

	public boolean isGameOver() {

		for(int i=0;i<this.getMaxCols();i++) {
			if(board[board.length-1][i]!=BoardCell.EMPTY) {
				return true;
			}
		}
		return false;
	}

	public int getScore() {
		return score;
	}

	public void nextAnimationStep() {
		if(isGameOver()) {
			return;
		}

		for(int i=board.length-1;i>0;i--) {
			board[i]=board[i-1];
		}

		board[0]=new BoardCell[board[0].length];
		for(int col=0;col<this.getMaxCols();col++) {
			this.setBoardCell(0, col, BoardCell.getNonEmptyRandomBoardCell(random));
		}
	}

	public void processCell(int rowIndex, int colIndex) {

		if(isGameOver()||board[rowIndex][colIndex]==BoardCell.EMPTY) {
			return;
		}

		Color color=board[rowIndex][colIndex].getColor();
		board[rowIndex][colIndex]=BoardCell.EMPTY;
		
		score++;

		for(int row=-strategy;row<=strategy;row++) {
			for(int col=-strategy;col<=strategy;col++) {
				score+=cellDelete(rowIndex,colIndex,row, col,color);
			}
		}

		int[]toRemove=new int[board.length];
		int counter=-1;
		for(int row=0;row<board.length-1;row++) {
			if(rowClaspe(row)) {
				counter++;
				toRemove[counter]=row;
				
			}
		}

		for(int j=0;j<=counter;j++) {

			for(int i=toRemove[j]-j;i<board.length-1;i++) {
				board[i]=board[i+1];
			}

			board[board.length-1]=new BoardCell[board[0].length];
			this.setRowWithColor(board.length-1, BoardCell.EMPTY);
		}

	}

	private int cellDelete(int row,int col,int x, int y,Color color) {
		if(-1<row+y&&row+y<board.length&&-1<col+x&&col+x<board[0].length&&board[row+y][col+x].getColor().equals(color)) {
			board[row+y][col+x]=BoardCell.EMPTY;
			return cellDelete(row+y,col+x,x,y,color)+1;
		}
		return 0;
	}

	private boolean rowClaspe(int row) {

		for(int col=0;col<board[0].length;col++) {

			if(board[row][col]!=BoardCell.EMPTY) {
				return false;
			}
		}
		return true;

	}
	
}
