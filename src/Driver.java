public class Driver {
   private String name;
   private int age;
   
   
   //constructors
   public Driver(String name, int age) {
      this.name = name;
      this.age = age;
   }
   public Driver() {
      this.name = "Charles Leclerc";
      this.age = 29;
   }
   
   
   // setters
   public void setAge(int age) {
      this.age = age;
   }
   public void setName(String name) {
      this.name = name;
   }
   
   
   // getters
   public int getAge() {
      return age;
   }
   public String getName() {
      return name;
   }
   
   
   // toString
   public String toString() {
      return (name + " " + age);
   }
}