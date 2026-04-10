package SudokuProject;
import java.util.ArrayList;
import java.util.Collections;

public class SudokuGenerator {
    private int[][] grid = new int[9][9];
    private int[][] solvedGrid = new int[9][9];
    public int removed = 0;
    private final int maxRemoved;

    public SudokuGenerator() {
        this(81);
    }

    public SudokuGenerator(int maxRemoved) {
        this.maxRemoved = maxRemoved;
        clearGrid();
        fillGrid();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                solvedGrid[i][j] = grid[i][j];
            }
        }

        printGrid();
        removeSquares();
    }

    public int getSolvedSquare(int r, int c) {
        return solvedGrid[r][c];
    }

    public int getSquare(int r, int c) {
        return grid[r][c];
    }

    public void setSquare(int r, int c, int val) {
        grid[r][c] = val;
    }

    public void printGrid() {
        System.out.print("   ");
        for (int k = 0; k < 9; k++) {
            System.out.print(" " + k);
            if ((k+1) % 3 == 0) {
                System.out.print("  ");
            }
        }
        System.out.print("\n  + ");
        for (int k = 0; k < 12; k++) {
            if ((k+1) % 4 == 0) {
                System.out.print("+ ");
            } else {
                System.out.print("- ");
            }
        }
        System.out.println();
        for (int i = 0; i < 9; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < 9; j++) {
                System.out.print(grid[i][j] == 0 ? "  " : grid[i][j] + " ");

                if ((j+1) % 3 == 0) {
                    System.out.print("| ");
                }
            }
            System.out.println();

            if ((i+1) % 3 == 0) {
                System.out.print("  + ");
                for (int k = 0; k < 12; k++) {
                    if ((k+1) % 4 == 0) {
                        System.out.print("+ ");
                    } else {
                        System.out.print("- ");
                    }
                }
                System.out.println();
            }
        }
    }

    private void removeSquares() {
        int[] coords = generateSquare();

        int temp = grid[coords[0]][coords[1]];
        grid[coords[0]][coords[1]] = 0;
        removed++;

        int val = countSolutions();
        if (val > 1 || removed > maxRemoved) {
            grid[coords[0]][coords[1]] = temp;
            removed--;
            return;
        }

        removeSquares();
    }

    private int[] generateSquare() {
        int i, j;
        do {
            i = (int) (Math.random() * 9);
            j = (int) (Math.random() * 9);
        } while (grid[i][j] == 0);

        return new int[] {i, j};
    }

    private int countSolutions() {
        if (grid[0][0] != 0) {
            return countSolutions(0, 0, grid[0][0]);
        }

        ArrayList<Integer> valid = getAllValid(0, 0);

        int count = 0;
        for (int i = 0; i < valid.size(); i++) {
            count += countSolutions(0, 0, valid.get(i));
        }

        grid[0][0] = 0;
        return count;
    }

    private int countSolutions(int row, int col, int val) {
        int temp = grid[row][col];
        grid[row][col] = val;

        int oldRow = row;
        int oldCol = col;

        row += 1;
        if (row >= grid.length) {
            row = 0;
            col += 1;
        }
        if (col >= grid[0].length) {
            grid[oldRow][oldCol] = temp;
            return 1;
        }

        if (grid[row][col] != 0) {
            int count = countSolutions(row, col, grid[row][col]);
            grid[oldRow][oldCol] = temp;
            return count;
        }

        ArrayList<Integer> valid = getAllValid(row, col);

        if (valid.size() == 0) {
            grid[oldRow][oldCol] = temp;
            return 0;
        }

        int count = 0;
        for (int i = 0; i < valid.size(); i++) {
            count += countSolutions(row, col, valid.get(i));
        }

        grid[oldRow][oldCol] = temp;
        return count;
    }

    private void fillGrid() {
        fillGrid(0, 0, (int) (Math.random() * 9) + 1);
    }

    private boolean fillGrid(int row, int col, int val) {
        grid[row][col] = val;

        int oldRow = row;
        int oldCol = col;

        row += 1;
        if (row >= grid.length) {
            row = 0;
            col += 1;
        }
        if (col >= grid[0].length) {
            return true;
        }

        ArrayList<Integer> valid = getAllValid(row, col);

        if (valid.size() == 0) {
            grid[oldRow][oldCol] = 0;
            return false;
        }

        for (int i = 0; i < valid.size(); i++) {
            boolean found = fillGrid(row, col, valid.get(i));
            if (found) {
                return true;
            }
        }

        grid[oldRow][oldCol] = 0;
        return false;
    }

    private void clearGrid() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                grid[i][j] = 0;
            }
        }
    }

    private ArrayList<Integer> getAllValid(int row, int col) {
        ArrayList<Integer> valid = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            boolean continueLoop = true;
            for (int j = 0; j < 9; j++) {
                if (grid[j][col] == i || grid[row][j] == i) {
                    continueLoop = false;
                    break;
                }
            }
            for (int j = (row / 3) * 3; j < (row / 3) * 3 + 3; j++) {
                for (int k = (col / 3) * 3; k < (col / 3) * 3 + 3; k++) {
                    if (grid[j][k] == i) {
                        continueLoop = false;
                        break;
                    }
                }
            }
            if (!continueLoop) {
                continue;
            }

            valid.add(i);
        }

        Collections.shuffle(valid);
        return valid;
    }
}