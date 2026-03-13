import org.junit.jupiter.api.Test;

public class CheckerTest {
    @Test
    public void testCheckWin() {
        Board board = new Board(5);
        board.placeMark(0, 0, Cellstate.X);
        board.placeMark(0, 1, Cellstate.X);
        board.placeMark(0, 2, Cellstate.X);
        board.placeMark(0, 3, Cellstate.X);
        board.placeMark(0, 4, Cellstate.X);
        Checker checker = new Checker(board);
        assert checker.checkWin(0, 1);
        board.placeMark(0, 4, Cellstate.EMPTY);
        assert !checker.checkWin(0, 3);
    }

    @Test
    public void testCheckFour() {
        Board board = new Board(5);
        board.placeMark(0, 0, Cellstate.X);
        board.placeMark(0, 1, Cellstate.X);
        board.placeMark(0, 2, Cellstate.X);
        board.placeMark(0, 3, Cellstate.X);
        Checker checker = new Checker(board);
        assert checker.checkFour(0, 2);
        board.placeMark(0, 0, Cellstate.EMPTY);
        assert !checker.checkFour(0, 1);
    }

    @Test
    public void testCheckThree() {
        Board board = new Board(5);
        board.placeMark(0, 0, Cellstate.X);
        board.placeMark(0, 1, Cellstate.X);
        board.placeMark(0, 2, Cellstate.X);
        Checker checker = new Checker(board);
        assert checker.checkThree(0,1);
        board.placeMark(0, 0, Cellstate.EMPTY);
        assert !checker.checkThree(0, 2);
    }
}
