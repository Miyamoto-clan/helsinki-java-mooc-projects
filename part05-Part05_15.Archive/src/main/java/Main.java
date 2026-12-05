
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> ids = new ArrayList<>();

        while (true) {
            System.out.println("Identifier? (empty will stop)");
            String id = scanner.nextLine();
            if (id.isEmpty()) {
                break;
            }

            System.out.println("Name? (empty will stop)");
            String name = scanner.nextLine();
            if (name.isEmpty()) {
                break;
            }

            // store the item here screen for duplicates
            if (!ids.contains(id)) {
                ids.add(id);
                names.add(name);
            }
        }

        // print all items here
        System.out.println("==Items==");
        for (int i = 0; i < ids.size(); i++) {
            System.out.println(ids.get(i) + ": " + names.get(i));
        }
    }
}
