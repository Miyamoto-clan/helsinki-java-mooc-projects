
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String text = scanner.nextLine();
            if (text.isEmpty()) {
                break;
            }
            String[] frag = text.split(" ");
            for (int i = 0; i < frag.length; i++) {
                if (frag[i].contains("av")) {
                    System.out.println(frag[i]);
                }
            }
        }

    }
}
