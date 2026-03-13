import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class BoardTest {
    @Test
    public void testBoard() {
        Board board = new Board(3);
        assert board.getCells().length == 3;
    }

    @Test
    public void testBoardSize() {
        Board board = new Board(99);
        assert board.getCells().length == 99;
        assertThrows(IllegalArgumentException.class, () -> new Board(-1));
    }

    @Test
    public void testBoardGetCell() {
        Board board = new Board(3);
        Cell cell = board.getCell(0, 0);
        assert cell != null;
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, 4));
    }

    @Test
    public void testBoardPlaceMark() {
        Board board = new Board(3);
        board.placeMark(0, 0, Cellstate.X);
        assert board.getCell(0, 0).getState() == Cellstate.X;
        assertThrows(IndexOutOfBoundsException.class, () -> board.placeMark(-1, 0, Cellstate.X));
        assertThrows(IndexOutOfBoundsException.class, () -> board.placeMark(0, 4, Cellstate.X));
    }

    @Test
    public void testBoardIsFull() {
        Board board = new Board(3);
        for (int i = 0; i < board.getCells().length; i++) {
            for (int j = 0; j < board.getCells()[i].length; j++) {
                board.placeMark(i, j, Cellstate.X);
            }
        }
        assert board.isFull();
        board.placeMark(0, 0, Cellstate.EMPTY);
        assert !board.isFull();
    }
}
