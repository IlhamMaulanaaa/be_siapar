package com.siagaapar.util;

public class GridLayoutUtil {

    private final int rows;
    private final int cols;
    private final String[][] grid;
    private static final String EMPTY = "[ ]";
    private static final String APAR = "[A]";

    public GridLayoutUtil(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.grid[i][j] = EMPTY;
            }
        }
    }

    public void placeApar(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            grid[row][col] = APAR;
        }
    }

    public String[][] getGrid() {
        String[][] result = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = this.grid[i][j];
            }
        }
        return result;
    }

    public String renderToString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Denah APAR (").append(rows).append("x").append(cols).append(")\n");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(grid[i][j]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
