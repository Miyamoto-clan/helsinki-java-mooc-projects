
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Items {

    public static void main(String[] args) {
        // implement here your program that uses the class Item

        ArrayList<Item> items = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Name: ");
            String object = scanner.nextLine();
            if (object.isEmpty()) {
                break;
            }
            items.add(new Item(object));
        }
        for (Item item : items) {
            System.out.println(item);
        }
    }
}
