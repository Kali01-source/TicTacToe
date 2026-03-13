import org.junit.jupiter.api.Test;

public class CellTest {
    @Test
    public void testCell() {
        Cell cell = new Cell();
        assert cell.isEmpty();
    }

    @Test
    public void testCellState() {
        Cell cell = new Cell();
        cell.setState(Cellstate.X);
        assert cell.getState() == Cellstate.X;
    }
}
