# Sudoku Puzzle Generator and Game by Ethan Jones

This project uses a SudokuGenerator class to fill in the squares of an empty sudoku board, using randomly generated numbers so that it’s different every time while still fulfilling the rules of sudoku. Once it has a fully solved sudoku board, it will then remove squares randomly from that sudoku board until it finds that there’s more than one solution to the puzzle, and then leaves it so that there is one unique solution to the puzzle while still being difficult to solve. It then can either use a GUI or a console application to try to fill in the blank squares and count the number of mistakes the user makes until it’s solved.

## Running the Program

Once cloned, you have two options to run the program. As long as you have some sort of JDK or Java Environment, you can either run ConsoleGame.java or Game.java. <br>

Run 
```
java -cp out [Game/ConsoleGame].java
```

Or you can copy the files to an environment like CodeHS java swing and they will work when you press run.

### ConsoleGame
For the console game, it will print out the grid each time and ask you to enter 3 numbers like so: 001. The first number is the row indexed 0-8, the second is the column enetered 0-8, and the 3rd is the number you want to guess for the corresponding square. If you get it right, it will fill in that number, and if you get it wrong, it will count it as a mistake. Once you have completely filled it in, it will give you your total mistakes.

### GUI game
This version uses Java Swing, so you must make sure that is enabled in the environment you are running it in. The GUI was tested on only one device and may not work or scale properly on yours; the logic of the game is still identical to ConsoleGame and fully playable there. If it does work, then you should see a window pop up with a grid and numbers 1-9 on the bottom. If you click on the bottom numbers, they should highlight to indicate that is the number you are selecting, and then you can click on any empty grid to guess that number. You can deselect by pressing again or select another number from the bottom panel. The game will always display how many mistakes you have made at the top of the window.

## Algorithmic Generation

The full sudoku board is generated through the process of recursive backtracking. It goes one by one through each square, and obtains every possible number that can go there by eliminating numbers if they are in the same row, column, or box. For each of those valid numbers, we recursively call the same method so that it creates a branch where every possible option is explored. We also shuffle the order of these valid options; if they weren’t shuffled, then the only square randomly generated is the first square, which would give only 9 possible grids. The method will return true if it just filled in the last square on the grid, and false if there are no valid options for the grid. If it cannot find any valid squares, it will undo the last move and explore a different branch, and once a method returns true, then all methods higher up on the branch will immediately return true and end the method, making it much faster than other algorithms which must explore every branch.

## Included Files
ConsoleGame.java <br>
Game.java<br>
SudokuGenerator.java<br>
DesignDocument.pdf<br>
README.md
