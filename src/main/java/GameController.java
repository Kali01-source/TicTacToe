public class GameController {
    private final Board board;
    private final Checker checker;
    private Cellstate player;

    public GameController(int size) {
        board = new Board(size);
        checker = new Checker(this.board);
        player = Cellstate.X;
    }

    public Board getBoard() {
        return board;
    }

    public void playMove(int i, int j) throws IndexOutOfBoundsException {
        if (board.getCell(i, j).getState() != Cellstate.EMPTY) { return; }
        if (i < 0 || i >= board.getCells().length || j < 0 || j >= board.getCells()[i].length) throw new IndexOutOfBoundsException("Invalid move coordinates: (" + i + ", " + j + ")");
        board.placeMark(i, j, player == Cellstate.X ? Cellstate.X : Cellstate.O);
        if (checker.checkWin(i, j)) {
            UIManager.winDisplay(player);
        } else if (board.isFull()) {
            UIManager.winDisplay(Cellstate.EMPTY);
        }
        if (checker.checkFour(i, j)) {
            PenaltyManager.removeOne(board, player, i, j);
            PenaltyManager.removeOne(board, player, i, j);
        } else if (checker.checkThree(i, j)) {
            PenaltyManager.removeOne(board, player, i, j);
        }

        switchPlayer();
    }

    private void switchPlayer() {
        player = player == Cellstate.X ? Cellstate.O : Cellstate.X;
    }

    public static void main(String[] args) {
        UIManager.menuWindow();
    }
}
