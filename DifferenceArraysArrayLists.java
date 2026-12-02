import java.util.ArrayList;

public class DifferenceArraysArrayLists {
    public static void main(String[] args) {

        // yoou cant change the size of arrays
        String[] groceries = {"Milk", "Eggs", "Bread"};

        System.out.println("Grocery Array:");

        for (String item : groceries) {
            System.out.println(item);
        }

        System.out.println("Array size: " + groceries.length);

        // arraylists can change in size
        ArrayList<String> groceryList = new ArrayList<>();

        groceryList.add("Milk");
        groceryList.add("Eggs");
        groceryList.add("Bread");
        groceryList.add("Butter");

        System.out.println("\nGrocery ArrayList:");

        for (String item : groceryList) {
            System.out.println(item);
        }

        // arrays use length while arraylists use size()
        System.out.println("ArrayList size: " + groceryList.size());

    }
}