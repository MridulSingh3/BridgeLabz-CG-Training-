import java.util.*;

public class Terrain_Map_Saddle_Point_Lookout_Spotter {
    public static void main(String[] args) {
        int[][] grid = { { 3, 7, 8 }, { 9, 11, 13 }, { 15, 16, 17 } };

        for (int i = 0; i < 3; i++) {
            int min = grid[i][0];
            int col = 0;

            for (int j = 1; j < 3; j++) {
                if (grid[i][j] < min) {
                    min = grid[i][j];
                    col = j;
                }
            }

            boolean isMax = true;
            for (int k = 0; k < 3; k++) {
                if (grid[k][col] > min) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + min + " at (Row " + (i + 1) + ", Col " + (col + 1) + ")");
                return;
            }
        }
    }
}
