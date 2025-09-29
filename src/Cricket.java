public abstract class Cricket implements iCricket{
    private String batmansName;
    private String stadiumName;
    private int totalRunsScored;

     public Cricket (String batmansName, String stadiumName,int totalRunsScored){
         this.batmansName = batmansName;
         this.stadiumName = stadiumName;
         this.totalRunsScored = totalRunsScored;
     }

    public String getBatmansName() {
        return batmansName;
    }

    public String getStadiumName() {
        return stadiumName;
    }

    public int getTotalRunsScored() {
        return totalRunsScored;
    }
}
