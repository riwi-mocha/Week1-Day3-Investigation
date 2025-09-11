import java.util.HashMap;

public class Challenge3 {
    public static void main(String[] args) {
        
        HashMap<String,Integer> treasures = new HashMap<>();

        treasures.put("Gold", 100);
        treasures.put("Silver", 50);
        treasures.put("Diamonds", 5);

        System.out.println("El usuario tiene " + treasures.get("Diamonds") + " diamantes.");
        treasures.put("Gold", 200);

        System.out.println("El nuevo valor del oro es " + treasures.get("Gold"));

    }
}
