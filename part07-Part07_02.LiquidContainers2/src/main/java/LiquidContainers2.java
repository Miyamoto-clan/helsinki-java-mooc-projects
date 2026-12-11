
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Container first = new Container();
        Container second = new Container();

        while (true) {
            System.out.println(first + " first");
            System.out.println(second + " second");
            String input = scan.nextLine();

            if (input.equalsIgnoreCase("quit")) {
                break;
            }
            String[] parts = input.split(" ");
            String command = parts[0];
            int amount = Integer.parseInt(parts[1]);

            if (command.equalsIgnoreCase("add")) {
                first.add(amount);
            } else if (command.equalsIgnoreCase("move")) {
                int toMove = amount;
                if (toMove > first.contains()) {
                    toMove = first.contains();
                }
                first.remove(toMove);
                second.add(toMove);
            } else if (command.equalsIgnoreCase("remove")) {
                second.remove(amount);
            }
        }
    }
}
