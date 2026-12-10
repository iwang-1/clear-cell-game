import model.*;
import java.util.Random;

public class Main {
	static void check(boolean ok, String what) {
		if (!ok) throw new AssertionError(what);
	}

	public static void main(String[] args) {
		ClearCellGame g = new ClearCellGame(5, 4, new Random(1), 1);
		check(!g.isGameOver() && g.getScore() == 0, "starts empty");

		g.nextAnimationStep();
		for (int c = 0; c < 4; c++) check(g.getBoardCell(0, c) != BoardCell.EMPTY, "new top row is filled");

		ClearCellGame h = new ClearCellGame(5, 4, new Random(1), 1);
		h.setBoardCell(0, 0, BoardCell.RED);
		h.setBoardCell(0, 1, BoardCell.RED);
		h.setBoardCell(1, 0, BoardCell.RED);
		h.setBoardCell(1, 1, BoardCell.BLUE);
		h.processCell(0, 0);
		check(h.getScore() == 3, "clicked cell plus the two neighbours of its color: " + h.getScore());
		check(h.getBoardCell(0, 0) == BoardCell.EMPTY || h.getBoardCell(1, 0) == BoardCell.EMPTY, "cleared cells are gone");

		ClearCellGame full = new ClearCellGame(3, 3, new Random(2), 1);
		for (int i = 0; i < 3; i++) full.nextAnimationStep();
		check(full.isGameOver(), "game ends once a cell reaches the bottom row");
		int before = full.getScore();
		full.processCell(0, 0);
		check(full.getScore() == before, "no moves after game over");
		System.out.println("clear cell checks passed");
	}
}
