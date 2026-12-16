public class RaceTeam {
   private String teamName;
   private int numEngineers;
   private double netWorth; //this is in millions
   private boolean passedInspection;
   private Driver driver;
   private static int teamCount = 0;
   
   //CONSTRUCTORS
   public RaceTeam() {
      this.teamName = "Scuderia Ferrari";
      this.numEngineers = 100;
      this.netWorth = 10000; //10 billion dollars. it is in millions because 10000000000 causes an overflow error
      this.passedInspection = true;
      this.driver = new Driver("Charles Leclerc", 29);
      teamCount ++;
   }
   public RaceTeam(String teamName, int numEngineers, double netWorth, boolean passedInspection, Driver driver) {
      this.teamName = teamName;
      this.numEngineers = numEngineers;
      this.netWorth = netWorth;       
      this.passedInspection = passedInspection;
      this.driver = driver;
      teamCount ++;
   }
   public RaceTeam(String teamName, double netWorth) {
      this.teamName = teamName;
      this.numEngineers = 0;
      this.netWorth = netWorth;
      this.passedInspection = false;
      //this.driver = driver;
      teamCount ++;
   }
   
   // setters
   public void setTeamName(String teamName) {
      this.teamName = teamName;
   }
   public void setNumEngineers(int numEngineers) {
      this.numEngineers = numEngineers;
   }
   public void setNetWorth(double netWorth) {
      this.netWorth = netWorth;
   }
   public void setPassedInspection(boolean passedInspection) {
      this.passedInspection = passedInspection;
   }
   public void setDriver(Driver driver) {
      this.driver = driver;
   }
   
   // getters
   public String getTeamName() {
      return teamName;
   }
   public int getNumEngineers() {
      return numEngineers;
   }
   public double getNetWorth() {
      return netWorth;
   }
   public boolean getPassedInspection() {
      return passedInspection;
   }
   
   public String toString() {
      return (teamName + ", " + numEngineers + ", " + netWorth + ", " + passedInspection);
   }
   public int getObjectCount() {
      return teamCount;
   }
   public String getDriver() {
      return driver.toString();
   }
}