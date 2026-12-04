import java.util.ArrayList;

public class Sandwich {
   private ArrayList<Topping> toppings;
   private int numberOfToppings;
   private String name;
   private Topping wrapType;
   public Sandwich() {
      name = "BLT";
      toppings = new ArrayList();
      toppings.add(new Topping("bacon", 100, 8.2, 20.0));
      toppings.add(new Topping("lettuce", 10, 0.0, 15.0));
      toppings.add(new Topping("tomato", 25, 0.0, 17.0));
      wrapType = new Topping("bread", 100, 2.5, 50.0);
      numberOfToppings = 3;
   }
   public Sandwich(String name, ArrayList<Topping> toppings, int numberOfToppings, Topping wrapType) {
      this.name = name;
      this.toppings = toppings;
      this.numberOfToppings = numberOfToppings;
      this.wrapType = wrapType;
   }
   // automatically initializes number of toppings & adds bread/wrap
   public Sandwich(String name, ArrayList<Topping> toppings, boolean isWrap) {
      this.name = name;
      this.toppings = toppings;
      this.numberOfToppings = toppings.size();
      this.wrapType = new Topping("", 0, 0.0, 0.0);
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
   public void addTopping(Topping t) {
      addTopping(t, toppings.size());
      numberOfToppings++;
   }
   public void addTopping(Topping t, int index) {
      toppings.add(index, t);
   }
   public Topping getTopping(int index) {
      return toppings.get(index);
   }
   public boolean hasTopping(String name) {
      for (int i = 0; i < toppings.size(); i++) {
         if (toppings.get(i).equals(name)) return true;
      }
      return false;
   }
   // return list of toppings
   public String getToppings() {
      String str = wrapType.getName() + ", ";
      for (int i = 0; i < toppings.size(); i++) {
         str += toppings.get(i).getName() + ", ";
      }
      str += wrapType.getName();
      return str;
   }
   // return overview of sandwich
   public String sandwichInfo() {
      ArrayList<Topping> arr = new ArrayList<>(toppings);
      arr.add(wrapType);
      arr.add(wrapType);
      Topping t = Topping.tally(arr);
      String str = "sandwich: " + name + "\n";
      str += "ingredients: " + getToppings() + ", total toppings: " + numberOfToppings + "\n";
      str += "weight: " + t.getWeight() + "g, calories: " + t.getCalories() + ", protein: " + t.getProtein() + "g\n";
      return str;
   }
   // add bread on top and bottom
   public void addBread() {
      wrapType = new Topping("bread", 100, 2.5, 50.0);
   }
   // wrap in lettuce for a healthier alternative
   public void lettuceWrap() {
      wrapType = new Topping("lettuce", 10, 0.0, 15.0);
   }
   // grill (adds calories from oil)
   public void grill() {
      wrapType = new Topping(wrapType.getName(), wrapType.getCalories() + 75, wrapType.getProtein(), wrapType.getWeight());
   }
   public String toString() {
      return sandwichInfo();
   }
}