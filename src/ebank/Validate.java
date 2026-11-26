package ebank;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Validate {
    private static final Scanner in = new Scanner(System.in);

    /**
     * Checks if the user's input choice is an integer within the specified range [min, max].
     *
     * @param min Minimum valid option
     * @param max Maximum valid option
     * @return Validated integer within range
     */
    public static int checkInputIntLimit(int min, int max) {
        while (true) {
            try {
                int result = Integer.parseInt(in.nextLine().trim());
                if (result < min || result > max) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (NumberFormatException e) {
                // Thong bao khi nhap sai lua chon trong menu
                System.err.println("Invalid choice. Please input in range [" + min + ", " + max + "]: ");
            }
        }
    }

    /**
     * Reads a line from the user input.
     *
     * @return Trimmed string entered by user
     */
    public static String readInputString() {
        return in.nextLine().trim();
    }
}
