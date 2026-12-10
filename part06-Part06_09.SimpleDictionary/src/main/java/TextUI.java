import java.util.Scanner;

public class TextUI {
    private final Scanner scanner;
    private final SimpleDictionary dictionary;

    public TextUI(Scanner scanner, SimpleDictionary dictionary) {
        this.dictionary = dictionary;
        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.print("Command: ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("end")) {
                System.out.println("Bye bye!");
                break;
            } else if (input.equalsIgnoreCase("add")) {
                System.out.print("Word: ");
                String word = scanner.nextLine();
                System.out.print("Translation: ");
                String translation = scanner.nextLine();
                this.dictionary.add(word, translation);
            } else if (input.equalsIgnoreCase("search")) {
                System.out.print("To be translated: ");
                String word = scanner.nextLine();
                String translation = this.dictionary.translate(word);
                if (translation == null) {
                    System.out.println("Word " + word + " was not found");
                } else {
                    System.out.println(translation);
                }
            } else {
                System.out.println("Unknown command");
            }
        }
    }
}
