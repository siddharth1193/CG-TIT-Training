package day05;

public class SaddlePoint {

    public static void main(String[] args) {

        int[][] grid = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        boolean found = false;

        for (int i = 0; i < grid.length; i++) {

            int minCol = 0;

            for (int j = 1; j < grid[i].length; j++) {

                if (grid[i][j] < grid[i][minCol]) {
                    minCol = j;
                }
            }

            boolean isSaddle = true;

            for (int k = 0; k < grid.length; k++) {

                if (grid[k][minCol] > grid[i][minCol]) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {

                System.out.println("Saddle Point: "
                    + grid[i][minCol]
                    + " at (Row " + (i + 1)
                    + ", Col " + (minCol + 1) + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}
