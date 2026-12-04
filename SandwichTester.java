import java.util.ArrayList;

public class SandwichTester {
   public static void main(String[] args) {
      Sandwich s1 = new Sandwich();
      Sandwich s2 = new Sandwich("plain hoagie", new ArrayList<>(), 0, new Topping("hoagie roll", 150, 3.0, 75.0));
      var tlist = new ArrayList<Topping>();
      tlist.add(new Topping("ham", 150, 10.0, 20.0));
      tlist.add(new Topping("cheese", 75, 4.0, 13.0));
      Sandwich s3 = new Sandwich("ham and cheese", tlist, true);
      
      System.out.println(s1);
      System.out.println(s2);
      System.out.println(s3);
   }
}