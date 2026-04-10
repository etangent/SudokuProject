package SudokuProject;
import java.util.Scanner;

public class ConsoleGame {
    public static void main(String[] args) {
        SudokuGenerator gen = new SudokuGenerator();
        Scanner sc = new Scanner(System.in);
        
        int mistakes = 0;
        while (gen.removed > 0) {
            System.out.println("\nMistakes: " + mistakes + "; Squares Left: " + gen.removed + "\n");
            gen.printGrid();
            System.out.print("\nEnter your guess (e.g. 001): ");
            String ans = sc.next().trim();
            
            int r, c, val;

            try {
                r = Integer.valueOf(ans.substring(0, 1));
                c = Integer.valueOf(ans.substring(1, 2));
                val = Integer.valueOf(ans.substring(2, 3));
            } catch (Exception e) {
                System.out.println("Invalid Input!");
                continue;
            }

            if (r < 0 || c < 0 || r > 8 || c > 8 || val < 1 || val > 9) {
                System.out.println("Invalid Input!");
                continue;
            }

            if (gen.getSquare(r, c) != 0) {
                System.out.println("Lowkey that's already filled in gng");
                continue;
            }

            if (val == gen.getSolvedSquare(r, c)) {
                gen.setSquare(r, c, val);
                System.out.println("Correct!");
                gen.removed--;
                continue;
            }

            System.out.println("Incorrect...");
            mistakes++;
        }

        System.out.println("\n\n");
        gen.printGrid();
        System.out.println("\nYou finished with " + mistakes + " mistakes! Good job!");

        sc.close();
    }
}
