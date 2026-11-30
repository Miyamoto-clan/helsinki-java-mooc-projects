
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int oldest = 0;
        String elder = "";
        while (scanner.hasNextLine()) {
            String words = scanner.nextLine();
            if (words.isEmpty()) {
                break;
            }
            String[] items = words.split(",");
            int age = Integer.valueOf(items[1]);
            if (age > oldest) {
                oldest = age;
                elder = items[0];
            }
        }
        System.out.println("Name of the oldest: " + elder);
    }
}
