public class Cell {
    private Cellstate state;

    public Cell() {
        state = Cellstate.EMPTY;
    }

    public Cellstate getState() {
        return state;
    }
    public void setState(Cellstate state) {
        this.state = state;
    }
    public boolean isEmpty() {
        return state == Cellstate.EMPTY;
    }
}
