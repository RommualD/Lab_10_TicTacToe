import java.util.Scanner;

public class TicTacToe
{
    // Class-level variables (lab requirement)
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    public static int getRangedInt() {
        return 0;
    }

    public static boolean getYNConfirm() {
        return false;
    }


    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        boolean playAgain;

        do
        {
            clearBoard();
            String player = "X";
            int moveCount = 0;
            boolean done = false;

            while(!done)
            {
                display();

                int row = SafeInput.getRangedInt(in, "Enter row (1-3): ", 1, 3) - 1;
                int col = SafeInput.getRangedInt(in, "Enter col (1-3): ", 1, 3) - 1;

                // Validate move
                while(!isValidMove(row, col))
                {
                    System.out.println("Invalid move, try again.");
                    row = SafeInput.getRangedInt(in, "Enter row (1-3): ", 1, 3) - 1;
                    col = SafeInput.getRangedInt(in, "Enter col (1-3): ", 1, 3) - 1;
                }

                // Record move
                board[row][col] = player;
                moveCount++;

                // Check win or tie
                if(moveCount >= 5)
                {
                    if(isWin(player))
                    {
                        display();
                        System.out.println(player + " wins!");
                        done = true;
                    }
                    else if(isTie())
                    {
                        display();
                        System.out.println("It's a tie!");
                        done = true;
                    }
                }

                // Toggle player
                if(!done)
                {
                    if(player.equals("X"))
                        player = "O";
                    else
                        player = "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Play again?");

        } while(playAgain);

        System.out.println("Thanks for playing!");
    }

    // ================= HELPER METHODS =================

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
        System.out.println("-------------");
        for(int r = 0; r < ROWS; r++)
        {
            System.out.print("| ");
            for(int c = 0; c < COLS; c++)
            {
                System.out.print(board[r][c] + " | ");
            }
            System.out.println("\n-------------");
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
                board[2][2].equals(player)) ||

                (board[0][2].equals(player) &&
                        board[1][1].equals(player) &&
                        board[2][0].equals(player));
    }

    private static boolean isTie()
    {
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