import java.util.ArrayList;
import java.util.Scanner;

public class NumberOfStrings {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        int count = 0;
        while (true) {
            String words = scanner.nextLine();
            if (words.equals("end")) {
                break;
            }
            list.add(words);
            count++;
        }
        System.out.println(count);
    }
}
