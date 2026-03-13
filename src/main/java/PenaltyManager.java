import java.util.ArrayList;
import java.util.Random;

public class PenaltyManager {
    private static int[] selectRandomItem(Board b, Cellstate state) {
        ArrayList<int[]> options = new ArrayList<>();
        Random random = new Random();
        Cell[][] matrix = b.getCells();
        if (state == Cellstate.X) {
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix.length; j++) {
                    if (matrix[i][j].getState() == Cellstate.X) {
                        options.add(new int[]{i, j});
                    }
                }
            }
        } else {
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix.length; j++) {
                    if (matrix[i][j].getState() == Cellstate.O) {
                        options.add(new int[]{i, j});
                    }
                }
            }
        }
        if (options.isEmpty()) {
            return new int[]{-1, -1};
        }
        return options.get(random.nextInt(options.size()));
    }

    public static void removeOne(Board b, Cellstate c, int x, int y) {
        int[] rnd;
        do {
            rnd = selectRandomItem(b, c);
        } while (rnd[0] == x && rnd[1] == y);
        if (rnd[0] != -1) {
            b.placeMark(rnd[0], rnd[1], Cellstate.EMPTY);
        }
    }
}
