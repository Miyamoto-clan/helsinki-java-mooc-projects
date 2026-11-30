import java.util.ArrayList;
import java.util.Scanner;

public class OnlyTheseNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = 0;
        int first = 0;
        int last = 0;
        ArrayList<Integer> numbers = new ArrayList<>();
        while (true) {
            int number = Integer.valueOf(scanner.nextLine());
            if (number == -1) {
                break;
            }
            numbers.add(number);
            count += 1;
        }
        while (true) {
            System.out.println("From where? ");
            first = Integer.valueOf(scanner.nextLine()); // 1st index
            if (first < count && first >= 0) {
                break;
            }
        }
        while (true) {
            System.out.println("To where? ");
            last = Integer.valueOf(scanner.nextLine()); // 2nd index
            if (last > first && last < count) {
                break;
            }
        }
        System.out.println(numbers.get(first));
        System.out.println(numbers.get(last));
    }
}
