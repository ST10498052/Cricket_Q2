public class CricketRunsScored extends Cricket{
    public CricketRunsScored(String batmansName, String stadiumName, int totalRunsScored) {
        super(batmansName, stadiumName, totalRunsScored);
    }

    @Override
    public String getBatsman() {
        return getBatmansName();
    }

    @Override
    public String getStadium() {
        return getStadiumName();
    }

    @Override
    public int getRunsScored() {
        return getTotalRunsScored();
    }
    public void printReport(){
        System.out.println("\nBatsman Runs Scored Report");
        System.out.println("*************************************");
        System.out.println("Cricket Player: " + getBatsman());
        System.out.println("Stadium: " + getStadium());
        System.out.println("Total Runs Scored: " + getRunsScored());
    }
}
