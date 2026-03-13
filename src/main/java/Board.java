public class Board {
    private final Cell[][] cells;

    public Board(int size) throws IllegalArgumentException {
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be positive");
        }
        cells = new Cell[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                cells[i][j] = new Cell();
            }
        }
    }

    public Cell getCell(int i, int j) throws IndexOutOfBoundsException{
        if (i < 0 || i >= cells.length || j < 0 || j >= cells[i].length) {
            throw new IndexOutOfBoundsException("Cell index out of bounds");
        }
        return cells[i][j];
    }

    public void placeMark(int i, int j, Cellstate c) throws IndexOutOfBoundsException{
        if (i < 0 || i >= cells.length || j < 0 || j >= cells[i].length) {
            throw new IndexOutOfBoundsException("Cell index out of bounds");
        }
        cells[i][j].setState(c);
    }

    public boolean isFull() {
        for (Cell[] cell : cells) {
            for (Cell value : cell) {
                if (value.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public Cell[][] getCells() {
        Cell[][] copy = new Cell[cells.length][];
        for (int i = 0; i < cells.length; i++) {
            copy[i] = cells[i].clone();
        }
        return copy;
    }
}
