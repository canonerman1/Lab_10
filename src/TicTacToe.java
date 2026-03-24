import java.util.Scanner;

public class TicTacToe
{
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    public static void main(String[] args)
    {
        Scanner console = new Scanner(System.in);
        boolean playAgain;

        do
        {
            clearBoard();
            String player = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while(!gameOver)
            {
                display();

                int row, col;

                do
                {
                    row = SafeInput.getRangedInt(console, player + " enter row", 1, 3) - 1;
                    col = SafeInput.getRangedInt(console, player + " enter column", 1, 3) - 1;

                    if(!isValidMove(row, col))
                    {
                        System.out.println("That spot is already taken. Try again.");
                    }

                } while(!isValidMove(row, col));

                board[row][col] = player;
                moveCount++;

                // Check for win (only possible after 5 moves)
                if(moveCount >= 5 && isWin(player))
                {
                    display();
                    System.out.println(player + " wins!");
                    gameOver = true;
                }
                // Check for tie
                else if(moveCount == 9 || isTie())
                {
                    display();
                    System.out.println("It's a tie!");
                    gameOver = true;
                }
                else
                {
                    // Toggle player
                    player = player.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(console, "Play again?");

        } while(playAgain);

        System.out.println("Thanks for playing!");
    }

    // Helper Methods

    private static void clearBoard()
    {
        for(int r = 0; r < ROWS; r++)
        {
            for(int c = 0; c < COLS; c++)
            {
                board[r][c] = " ";
            }
        }
    }

    private static void display()
    {
        System.out.println("\nCurrent Board:");

        for(int r = 0; r < ROWS; r++)
        {
            for(int c = 0; c < COLS; c++)
            {
                System.out.print(" " + board[r][c] + " ");
                if(c < COLS - 1)
                    System.out.print("|");
            }
            System.out.println();

            if(r < ROWS - 1)
                System.out.println("---+---+---");
        }
    }

    private static boolean isValidMove(int row, int col)
    {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player)
    {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isRowWin(String player)
    {
        for(int r = 0; r < ROWS; r++)
        {
            if(board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player))
            {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player)
    {
        for(int c = 0; c < COLS; c++)
        {
            if(board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player))
            {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player)
    {
        return (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
                ||
                (board[0][2].equals(player) &&
                        board[1][1].equals(player) &&
                        board[2][0].equals(player));
    }

    private static boolean isTie()
    {
        // Simple version: check if board is full
        for(int r = 0; r < ROWS; r++)
        {
            for(int c = 0; c < COLS; c++)
            {
                if(board[r][c].equals(" "))
                {
                    return false;
                }
            }
        }
        return true;
    }
}
