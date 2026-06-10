package lr2;

class Snake {
    public static void main(String[] args) {

        int rows = 9;
        int cols = 9;

        int[][] grid = new int[rows][cols];
        int counter = 1;

        for (int r = 0; r < rows; r++) {
            if ((r & 1) == 0) {
                for (int c = 0; c < cols; c++) {
                    grid[r][c] = counter++;
                }
            } else {
                for (int c = cols - 1; c >= 0; c--) {
                    grid[r][c] = counter++;
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
    }
}


