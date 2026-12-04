
import org.w3c.dom.ls.LSOutput;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        System.out.println("File:");
        String file = scanner.nextLine();

        try (Scanner scan = new Scanner(Paths.get(file))) {
            while (scan.hasNextLine()) {
                list.add(scan.nextLine());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        System.out.println("Team:");
        String team = scanner.nextLine();
        int games = 0;
        int wins = 0;
        int losses = 0;

        for (String line : list) {
            String[] parts = line.split(",");
            int scoreHome = Integer.valueOf((parts[2]));
            int scoreVisit = Integer.valueOf(parts[3]);

            if (parts[0].equals(team)) {
                games++;
                if (scoreHome > scoreVisit) {
                    wins++;
                } else {
                    losses++;
                }
            } else if(parts[1].equals(team)) {
                games++;
                if (scoreVisit > scoreHome) {
                    wins++;
                } else {
                    losses++;
                }
            }
        }
        System.out.println("Games: "+ games);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);
    }
}