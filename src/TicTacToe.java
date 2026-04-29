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
                System.out.println("\n--- Human Turn (" + humanSymbol + ") ---");
                int slot = getUserInput();
                int row = getRowFromSlot(slot);
                int col = getColFromSlot(slot);

                if (isValidMove(row, col)) {
                    placeMove(row, col, humanSymbol);
                    if (hasWon(humanSymbol)) {
                        printBoard();
                        System.out.println("Congratulations! You won!");
                        gameOver = true;
                    } else if (isDraw()) {
                        printBoard();
                        System.out.println("It's a draw!");
                        gameOver = true;
                    }
                    isHumanTurn = false;
                } else {
                    System.out.println("Invalid move! Try again.");
                }
            } else {
                System.out.println("\n--- Computer Turn (" + computerSymbol + ") ---");
                computerMove();
                if (hasWon(computerSymbol)) {
                    printBoard();
                    System.out.println("Computer wins! Better luck next time.");
                    gameOver = true;
                } else if (isDraw()) {
                    printBoard();
                    System.out.println("It's a draw!");
                    gameOver = true;
                }
                isHumanTurn = true;
            }
        }
    }

    /**
     * UC10: Traverses the board to check for any remaining empty cells.
     * Output: true if draw (no empty cells), false otherwise.
     */
    static boolean isDraw() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == '-') {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean hasWon(char symbol) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                    (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                return true;
            }
        }
        if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
                (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) {
            return true;
        }
        return false;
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
                System.out.println("Computer placed at slot " + slot);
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
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    static int getRowFromSlot(int slot) { return (slot - 1) / 3; }
    static int getColFromSlot(int slot) { return (slot - 1) % 3; }

    static void tossAndAssignSymbols() {
        Random random = new Random();
        isHumanTurn = random.nextBoolean();
        humanSymbol = isHumanTurn ? 'X' : 'O';
        computerSymbol = isHumanTurn ? 'O' : 'X';
    }

    static void displayTossResult() {
        System.out.println("--- Game Setup ---");
        System.out.println(isHumanTurn ? "Human starts first!" : "Computer starts first!");
        System.out.println("Human: " + humanSymbol + " | Computer: " + computerSymbol);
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