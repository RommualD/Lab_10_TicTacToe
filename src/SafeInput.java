import java.util.Scanner;


public class SafeInput {


    // =========================
    // Part A
    // =========================
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";


        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);


        return retString;
    }


    // =========================
    // Part B
    // =========================
    public static int getInt(Scanner pipe, String prompt) {
        int value;


        while (true) {
            System.out.print("\n" + prompt + ": ");


            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                return value;
            } else {
                System.out.println("Invalid input!");
                pipe.nextLine(); // clear bad input
            }
        }
    }


    // =========================
    // Part C
    // =========================
    public static double getDouble(Scanner pipe, String prompt) {
        double value;


        while (true) {
            System.out.print("\n" + prompt + ": ");


            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                pipe.nextLine(); // clear buffer
                return value;
            } else {
                System.out.println("Invalid input!");
                pipe.nextLine(); // clear bad input
            }
        }
    }


    // =========================
    // Part D
    // =========================
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int value;


        while (true) {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");


            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                pipe.nextLine();


                if (value >= low && value <= high) {
                    return value;
                } else {
                    System.out.println("Out of range!");
                }
            } else {
                System.out.println("Invalid input!");
                pipe.nextLine();
            }
        }
    }


    // =========================
    // Part E
    // =========================
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double value;


        while (true) {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");


            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                pipe.nextLine();


                if (value >= low && value <= high) {
                    return value;
                } else {
                    System.out.println("Out of range!");
                }
            } else {
                System.out.println("Invalid input!");
                pipe.nextLine();
            }
        }
    }


    // =========================
    // Part F
    // =========================
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String input;


        while (true) {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine();


            if (input.equalsIgnoreCase("Y")) {
                return true;
            } else if (input.equalsIgnoreCase("N")) {
                return false;
            } else {
                System.out.println("Enter Y or N only.");
            }
        }
    }


    // =========================
    // Part G
    // =========================
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input;


        while (true) {
            System.out.print("\n" + prompt + ": ");
            input = pipe.nextLine();


            if (input.matches(regEx)) {
                return input;
            } else {
                System.out.println("Invalid format.");
            }
        }
    }


    // =========================
    // Part H
    // =========================
    public static void prettyHeader(String msg) {


        int width = 60;


        // top line
        for (int i = 0; i < width; i++) {
            System.out.print("*");
        }
        System.out.println();


        // middle line
        int innerWidth = width - 6; // 3 stars on each side
        int padding = innerWidth - msg.length();


        int leftPad = padding / 2;
        int rightPad = padding - leftPad;


        System.out.print("***");


        for (int i = 0; i < leftPad; i++) {
            System.out.print(" ");
        }


        System.out.print(msg);


        for (int i = 0; i < rightPad; i++) {
            System.out.print(" ");
        }


        System.out.println("***");


        // bottom line
        for (int i = 0; i < width; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
