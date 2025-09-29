package javaapplication;

import java.util.Scanner;


interface ICricket {
    String getBatsman();
    String getStadium();
    int getRunsScored();
}


abstract class Cricket implements ICricket {
    protected String batsmanName;
    protected String stadiumName;
    protected int runsScored;

    public Cricket(String batsmanName, String stadiumName, int runsScored) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }

    @Override
    public String getBatsman() {
        return batsmanName;
    }

    @Override
    public String getStadium() {
        return stadiumName;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }
}


class CricketRunsScored extends Cricket {
    public CricketRunsScored(String batsmanName, String stadiumName, int runsScored) {
        super(batsmanName, stadiumName, runsScored);
    }

    public void printReport() {
        System.out.println();
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("**************************");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
    }
}


public class application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("The cricketer name: ");
        String batsman = scanner.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = scanner.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runs;
        try {
            runs = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered. Using 0.");
            runs = 0;
        }

        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);
        report.printReport();

        scanner.close();
    }
}
