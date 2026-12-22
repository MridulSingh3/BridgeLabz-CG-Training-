import java.util.*;

public class Spiral_Clockwise_3x3_Warehouse_Shelf_Walk {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        int n = arr.length;
        int m = arr[0].length;

        List<Integer> result = new ArrayList<>();

        int srow = 0, erow = n - 1, scol = 0, ecol = m - 1;

        while (srow <= erow && scol <= ecol) {
            for (int j = scol; j <= ecol; j++) {
                result.add(arr[srow][j]);
            }
            for (int i = srow + 1; i <= erow; i++) {
                result.add(arr[i][ecol]);
            }
            for (int j = ecol - 1; j >= scol; j--) {
                if (srow == erow) {
                    break;
                }
                result.add(arr[erow][j]);
            }
            for (int i = erow - 1; i >= srow + 1; i--) {
                if (scol == ecol) {
                    break;
                }
                result.add(arr[i][scol]);
            }
            srow++;
            erow--;
            scol++;
            ecol--;
        }
        System.out.println("Spiral Order: " + result);
    }
}
