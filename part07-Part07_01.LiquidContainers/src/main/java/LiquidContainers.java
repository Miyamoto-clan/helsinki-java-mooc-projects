import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int full = 100;
        int empty = 0;
        int first = empty;
        int second = empty;

        while (true) {
            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");
            String input = scan.nextLine();
            if (input.equalsIgnoreCase("quit")) {
                break;
            }
            String[] parts = input.split(" ");
            String command = parts[0];
            int amount = Integer.parseInt(parts[1]);
            if (amount < empty) { // gate on negative numbers
                amount = empty;
            }
            // Commence arithmatic on containers
            if (command.equalsIgnoreCase("add")) {
                first += amount;
                if (first >= full) {
                    first = full;
                }
                if (first < empty) {
                    first = empty;
                }
            }
            if (command.equalsIgnoreCase("move")) {
                if (amount > first) {
                    second += first;
                    first = empty;
                } else if (amount >= empty) {
                    second += amount;
                    first -= amount;
                }
                if (second > full) {
                    second = full;
                }
            }
            if (command.equalsIgnoreCase("remove")) {
                if (amount > second) {
                    second = empty;

                } else if (amount >= empty) {
                    second -= amount;
                }
            }

        }
    }
}
