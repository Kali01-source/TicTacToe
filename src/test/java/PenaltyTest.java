import org.junit.jupiter.api.Test;

public class PenaltyTest {
    @Test
    public void testRemoveOne() {
        Board board = new Board(5);
        board.placeMark(0, 0, Cellstate.X);
        board.placeMark(0, 1, Cellstate.X);
        board.placeMark(0, 2, Cellstate.X);
        PenaltyManager.removeOne(board, Cellstate.X, 0, 0);
        Checker checker = new Checker(board);
        assert !checker.checkThree(0, 1);
        board = new Board(5);
        PenaltyManager.removeOne(board, Cellstate.X, 0, 0);
    }
}
