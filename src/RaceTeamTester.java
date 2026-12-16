public class RaceTeamTester {
   public static void main(String[] args) {
      // making drivers
      Driver Kimi  = new Driver("Kimi Antonelli", 18);
      
      //team creation
      RaceTeam Mercedes = new RaceTeam("Mercedes", 100, 6400, true, Kimi);
      RaceTeam Ferrari = new RaceTeam();
      RaceTeam Ford = new RaceTeam("Ford", 700);
      
      
      System.out.println(Ferrari.toString());
      System.out.println(Mercedes.toString());
      System.out.println(Ford.toString());
      
      System.out.println(Ferrari.getDriver());
      System.out.println(Mercedes.getDriver());
      System.out.println(RaceTeam.getObjectCount());
   }
}