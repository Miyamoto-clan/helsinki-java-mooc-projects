import java.util.Scanner;

public class UserInterface {

    private TodoList list;
    private Scanner scanner;

    public UserInterface(TodoList list, Scanner scanner) {
        this.list = list;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.print("Command: ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("stop")) {
                System.out.println("Bye bye!");
                break;
            } else if (input.equalsIgnoreCase("add")) {
                System.out.print("Task: ");
                String task = scanner.nextLine();
                this.list.add(task);
            } else if (input.equalsIgnoreCase("list")) {
                this.list.print();
            } else if (input.equalsIgnoreCase("remove")) {
                System.out.print("Which one is removed? ");
                int remove = Integer.parseInt(scanner.nextLine());
                this.list.remove(remove);
            } else {
                System.out.println("Unknown command: ");
            }
        }
    }
}
