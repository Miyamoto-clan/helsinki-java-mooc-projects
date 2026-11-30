
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalInformationCollection {

    public static void main(String[] args) {
        // implement here your program that uses the PersonalInformation class

        ArrayList<PersonalInformation> infoCollection = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        String nameFirst;
        String nameLast;
        String numberID;
        while (true) {
            System.out.println("First name:");
            nameFirst = scanner.nextLine();
            if (nameFirst.isEmpty()) {
                break;
            }
            System.out.println("Last name:");
            nameLast = scanner.nextLine();

            System.out.println("Identification number:");
            numberID = scanner.nextLine();

            infoCollection.add(new PersonalInformation(nameFirst, nameLast, numberID));
        }
        for (PersonalInformation info : infoCollection) {
            System.out.println(info.getFirstName() + " " + info.getLastName());
        }
    }
}
