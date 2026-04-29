import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    static boolean isHumanTurn;
    static boolean gameOver = false;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {
        tossAndAssignSymbols();
        displayTossResult();


        while (!gameOver) {
            printBoard();

            if (isHumanTurn) {
                System.out.println("\n--- Human Turn ---");
                int slot = getUserInput();
                int row = getRowFromSlot(slot);
                int col = getColFromSlot(slot);

                if (isValidMove(row, col)) {
                    placeMove(row, col, humanSymbol);
                    isHumanTurn = false; // Switch Turn
                } else {
                    System.out.println("Invalid move! Try again.");
                }
            } else {
                System.out.println("\n--- Computer Turn ---");
                computerMove();
                isHumanTurn = true; // Switch Turn
            }


        }
    }

    static void computerMove() {
        Random random = new Random();
        boolean moved = false;
        while (!moved) {
            int slot = random.nextInt(9) + 1;
            int row = getRowFromSlot(slot);
            int col = getColFromSlot(slot);
            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol);
                System.out.println("Computer placed " + computerSymbol + " in slot " + slot);
                moved = true;
            }
        }
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    static boolean isValidMove(int row, int col) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            return board[row][col] == '-';
        }
        return false;
    }

    static int getUserInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        return sc.nextInt();
    }

    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    static void tossAndAssignSymbols() {
        Random random = new Random();
        int toss = random.nextInt(2);
        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    static void displayTossResult() {
        System.out.println("--- Game Setup ---");
        System.out.println(isHumanTurn ? "Human starts first!" : "Computer starts first!");
        System.out.println("Human: " + humanSymbol + " | Computer: " + computerSymbol);
        System.out.println("------------------");
    }

    static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }
}