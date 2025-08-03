package com.example.sudokusolver.model;

public class SudokuBoard {
    private int[][] grid = new int[9][9];

    public SudokuBoard() {
        // Initialize all cells to 0
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                grid[i][j] = 0;
    }

    public int[][] getGrid() {
        return grid;
    }

    public void setGrid(int[][] grid) {
        this.grid = grid;
    }
}
