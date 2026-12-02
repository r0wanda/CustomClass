import java.util.ArrayList;

public class Sandwich {
   private ArrayList<String> toppings;
   private int numberOfToppings;
   private double weight;
   private int calories;
   private double protein;
   private String name;
   public Sandwich() {
      name = "BLT";
      toppings = new ArrayList();
      toppings.add("bacon");
      toppings.add("lettuce");
      toppings.add("tomato");
      weight = 0.75;
      calories = 300;
      protein = 12.5;
      numberOfToppings = 3;
   }
   public Sandwich(String name, ArrayList<String> toppings, int numberOfToppings, double weight, int calories, double protein) {
      this.name = name;
      this.toppings = toppings;
      this.numberOfToppings = numberOfToppings;
      this.weight = weight;
      this.calories = calories;
      this.protein = protein;
   }
   // automatically initializes number of toppings & adds bread/wrap
   public Sandwich(String name, ArrayList<String> toppings, double weight, int calories, double protein, boolean isWrap) {
      this.name = name;
      this.toppings = toppings;
      this.numberOfToppings = toppings.size();
      this.weight = weight;
      this.calories = calories;
      this.protein = protein;
      if (isWrap) lettuceWrap();
      else addBread();
   }
   public String getName() {
      return name;
   }
   public void setName(String n) {
      name = n;
   }
   // adds topping to sandwich
   public void addTopping(String name, double weight, int calories, double protein) {
      addTopping(name, weight, calories, protein, toppings.size());
   }
   public void addTopping(String name, double weight, int calories, double protein, int index) {
      toppings.add(index, name);
      this.weight += weight;
      this.calories += calories;
      this.protein += protein;
   }
   public String getTopping(int index) {
      return toppings.get(index);
   }
   public boolean hasTopping(String name) {
      for (int i = 0; i < toppings.size(); i++) {
         if (toppings.get(i).equals(name)) return true;
      }
      return false;
   }
   // cut the sandwich in half, halfing calories, protein, weight
   public void cutInHalf() {
      calories /= 2;
      protein /= 2;
      weight /= 2;
   }
   // return list of toppings
   public String getToppings() {
      String str = "";
      for (int i = 0; i < toppings.size(); i++) {
         str += toppings.get(i);
         if (i != toppings.size() - 1) str += ", ";
      }
      return str;
   }
   // return overview of sandwich
   public String sandwichInfo() {
      String str = "sandwich: " + name + "\n";
      str += "toppings: " + getToppings() + ", total " + numberOfToppings + "\n";
      str += "weight: " + weight + ", calories: " + calories + ", protein: " + protein + "\n";
   }
   // add bread on top and bottom
   public void addBread() {
      toppings.add(0, "bread");
      toppings.add("bread");
   }
   // wrap in lettuce for a healthier alternative
   public void lettuceWrap() {
      toppings.add(0, "lettuce");
      toppings.add("lettuce");
   }
   // grill (adds calories from oil)
   public void grill() {
      if (toppings.get(0).equals("bread") && toppings.get(toppings.size() - 1).equals("bread")) {
         toppings.set(0, "toast");
         toppings.set(toppings.size() - 1, "toast");
      }
      calories += 75;
   }
   public String toString() {
      return sandwichInfo();
   }
}