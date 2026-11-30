import java.util.ArrayList;
import java.util.Scanner;

public class OnTheList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }
            list.add(input);
        }
        System.out.print("Search for? ");
        String lookUp = scanner.nextLine();
        for (String lists : list) {
            if (lists.equals(lookUp)) {
                System.out.println(lookUp + " was found!");
                return;
            }
        }
        System.out.println(lookUp + " was not found!");
    }
}
