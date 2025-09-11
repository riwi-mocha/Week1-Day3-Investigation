import java.util.ArrayList;

public class Challenge2 {
    
    public static void main(String[] args) {
        
        ArrayList<String> backpack = new ArrayList<>();
        backpack.add("Sword");
        backpack.add("Map");
        backpack.add("Poison");

        System.out.println("Elementos originales de la mochila: ");
        for (String element : backpack) {
            System.out.println("-" + element);
        }

        System.out.print("Segundo elemento del array list: " + backpack.get(1));


        backpack.remove(0);

        System.out.println("\nElementos de la mochila luego de la actualizacion: ");
        for (String element : backpack) {
            System.out.println("-" + element);
        }


    }
}
