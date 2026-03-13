public class Checker {
    private final Board b;
    private final int[][] directions;

    public Checker(Board b) {
        this.b = b;
        directions = new int[][]{
                {0, 1},
                {1, 0},
                {1, 1},
                {1, -1}
        };
    }

    private int countInDirection(int x, int y, int dirX, int dirY, Cell target) {
        int count = 0;
        int n = b.getCells().length;

        int r = x + dirX;
        int c = y + dirY;

        while (r >= 0 && r < n && c >= 0 && c < n && b.getCells()[r][c].getState() == target.getState()) {
            count++;
            r += dirX;
            c += dirY;
        }

        return count;
    }

    private boolean checkN(int x, int y, int n) {
        Cell target = b.getCell(x, y);
        for (int[] dir : directions) {
            int count = 1;

            count += countInDirection(x, y, dir[0], dir[1], target);

            count += countInDirection(x, y, -dir[0], -dir[1], target);

            if (count >= n) {
                return true;
            }
        }

        return false;
    }

    public boolean checkWin(int x, int y) {
        return checkN(x, y, 5);
    }

    public boolean checkFour(int x, int y) {
        return checkN(x, y, 4);
    }

    public boolean checkThree(int x, int y) {
        return checkN(x, y, 3);
    }
}
