package com.example.sudokusolver.controller;

import com.example.sudokusolver.model.SudokuBoard;
import com.example.sudokusolver.service.SudokuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SudokuController {

    @GetMapping("/")
    public String showForm(Model model) {
        SudokuBoard board = new SudokuBoard();

        int[][] grid = new int[9][9];
        board.setGrid(grid);

        model.addAttribute("board", board);
        return "index";
    }

    @PostMapping("/solve")
    public String solveSudoku(@ModelAttribute("board") SudokuBoard board, Model model) {
        int[][] grid = board.getGrid();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] < 1 || grid[i][j] > 9) {
                    grid[i][j] = 0;
                }
            }
        }

        boolean solved = SudokuService.solve(grid);
        board.setGrid(grid);

        model.addAttribute("solved", solved);
        model.addAttribute("board", board);
        return "index";
    }
    @PostMapping("/reset")
    public String resetBoard(Model model) {
        SudokuBoard board = new SudokuBoard();
        board.setGrid(new int[9][9]);  // Empty grid
        model.addAttribute("board", board);
        return "index";
    }

}
