package SudokuProject;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Game extends JFrame {
    class Tile extends JButton {
        int r;
        int c;
        Tile(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    private JPanel top = new JPanel();
    private JLabel errors = new JLabel();
    private int mistakes = 0;

    private JPanel board = new JPanel();
    private SudokuGenerator gen = new SudokuGenerator();

    private JPanel buttons = new JPanel();
    private JButton currNum;

    public Game() {
        super("Sudoku");

        setBounds(300, 50, (int) (1.25 * 800), 800);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        errors.setFont(new Font("Arial", Font.BOLD, 40));
        errors.setHorizontalAlignment(JLabel.CENTER);
        errors.setText("Mistakes: " + mistakes);

        top.add(errors);
        add(top, BorderLayout.NORTH);

        board.setLayout(new GridLayout(9, 9));
        setUpTiles();
        add(board, BorderLayout.CENTER);

        buttons.setLayout(new GridLayout(1, 9));
        setUpButtons();
        add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void setUpTiles() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                Tile t = new Tile(r, c);
                t.setFocusable(false);
                int val = gen.getSquare(r, c);
                t.setFont(new Font("Arial", Font.BOLD, 20));

                if (val == 0) {
                    t.setText("");
                    t.setBackground(Color.WHITE);
                } else {
                    t.setText(val == 0 ? " " : String.valueOf(val));
                    t.setBackground(Color.LIGHT_GRAY);
                }

                if ((r == 2 && c == 2) || (r == 2 && c == 5) || (r == 5 && c == 2) || (r == 5 && c == 5)) {
                    t.setBorder(BorderFactory.createMatteBorder(1, 1, 5, 5, Color.black));
                }
                else if (r == 2 || r == 5) {
                    t.setBorder(BorderFactory.createMatteBorder(1, 1, 5, 1, Color.black));
                }
                else if (c == 2 || c == 5) {
                    t.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 5, Color.black));
                }
                else {
                    t.setBorder(BorderFactory.createLineBorder(Color.black));
                }

                t.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (t.getText() != "" || currNum == null) {
                            return;
                        }

                        int currSelected = Integer.valueOf(currNum.getText());
                        int solved = gen.getSolvedSquare(t.r, t.c);
                        if (currSelected == solved) {
                            t.setText(String.valueOf(solved));
                            t.setBackground(Color.LIGHT_GRAY);
                        } else {
                            mistakes += 1;
                            errors.setText("Mistakes: " + mistakes);
                        }
                    }
                });

                board.add(t);
            }
        }
    }

    public void setUpButtons() {
        for (int i = 1; i <= 9; i++) {
            JButton button = new JButton();
            button.setFocusable(false);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setText(String.valueOf(i));
            button.setBackground(Color.WHITE);
            buttons.add(button);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    if (button.equals(currNum)) {
                        currNum.setBackground(Color.WHITE);
                        currNum = null;
                        return;
                    }
                    if (currNum != null) {
                        currNum.setBackground(Color.white);
                    }
                    currNum = button;
                    currNum.setBackground(Color.yellow);
                }
            });
        } 
    }

    public static void main(String[] args) {
        Game game = new Game();
    }
}
