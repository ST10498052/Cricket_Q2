import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String batmansName;
        String stadiumName;
        int totalRunsScored;

        System.out.print("Enter the batsman's name: ");
        batmansName = scanner.nextLine();
        System.out.print("Enter stadium name: ");
        stadiumName = scanner.nextLine();
        System.out.print("Enter total runs scored");
        totalRunsScored = scanner.nextInt();
        CricketRunsScored cricketRunsScored = new CricketRunsScored(batmansName,  stadiumName, totalRunsScored);
        cricketRunsScored.printReport();

    }
}