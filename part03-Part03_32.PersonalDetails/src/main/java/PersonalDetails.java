import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sumYear = 0;
        int name = 0;
        int count = 0;
        String elder = "";
        while (scanner.hasNextLine()) {
            String words = scanner.nextLine();
            if (words.isEmpty()) {
                break;
            }
            String[] items = words.split(",");
            int names = items[0].length();
            int ageYear = Integer.valueOf(items[1]);
            sumYear += ageYear;
            count++;
            if (names > name) {
                name = names;
                elder = items[0];
            }
        }
        System.out.println("Longest name: " + elder);
        System.out.println("Average of the birth years: " + (1.0 * sumYear / count));
    }
}
