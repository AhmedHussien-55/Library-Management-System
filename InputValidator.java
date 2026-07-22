import java.util.Scanner;

public class InputValidator {
    private Scanner scanner;

    public InputValidator() {
        this.scanner = new Scanner(System.in);
    }

    public int getValidNumber(String prompt) {
        int number;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                number = Integer.parseInt(input);
                return number;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Please enter a valid number!");
            }
        }
    }

    public int getValidPositiveNumber(String prompt) {
        int number;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                number = Integer.parseInt(input);
                if (number > 0) {
                    return number;
                } else {
                    System.out.println("[ERROR] Please enter a positive number!");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid input! Please enter numbers only.");
            }
        }
    }

    public String getValidString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public String getValidTextOnly(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.matches("[a-zA-Z ]+")) {
                return input;
            } else {
                System.out.println("[ERROR] Please enter letters and spaces only (no numbers or symbols)!");
            }
        }
    }

    public String getYesOrNo(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("n")) {
                return input;
            } else {
                System.out.println("[ERROR] Please enter only (y) or (n)!");
            }
        }
    }

    public void waitForEnter() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public void close() {
        scanner.close();
    }
}