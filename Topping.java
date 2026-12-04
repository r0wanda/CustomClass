import java.util.ArrayList;

public class Topping {
   private String name;
   private int calories;
   private double protein;
   private double weight;
   public Topping(String n) {
      name = n;
   }
   public Topping(String n, int cals, double pro, double g) {
      name = n;
      calories = cals;
      protein = pro;
      weight = g;
   }
   public static Topping tally(ArrayList<Topping> toppings) {
      Topping t = new Topping("total");
      for (int i = 0; i < toppings.size(); i++) {
         Topping cur = toppings.get(i);
         t.calories += cur.getCalories();
         t.protein += cur.getProtein();
         t.weight += cur.getWeight();
      }
      return t;
   }
   public String getName() {
      return name;
   }
   public int getCalories() {
      return calories;
   }
   public double getProtein() {
      return protein;
   }
   public double getWeight() {
      return weight;
   }
   @Override
   public String toString() {
      return name + ": " + calories + " calories, " + protein + "g protein, " + weight + "g total weight";
   }
}