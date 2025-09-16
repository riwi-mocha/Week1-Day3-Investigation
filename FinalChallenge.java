import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FinalChallenge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] secretCodes = new int[3];
        System.out.println("Ingrese 3 codigos secretos:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Codigo " + (i + 1) + ": ");
            secretCodes[i] = sc.nextInt();
        }

        ArrayList<String> explorers = new ArrayList<>();
        System.out.println("\nIngrese 3 exploradores:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Explorador " + (i + 1) + ": ");
            explorers.add(sc.next());
        }

        HashMap<String, Integer> goldFound = new HashMap<>();
        System.out.println("\nIngrese el oro encontrado por cada explorador:");
        for (String explorer : explorers) {
            System.out.print(explorer + ": ");
            int gold = sc.nextInt();
            goldFound.put(explorer, gold);
        }

        String topExplorer = "";
        int maxGold = -1;
        for (Map.Entry<String, Integer> entry : goldFound.entrySet()) {
            if (entry.getValue() > maxGold) {
                maxGold = entry.getValue();
                topExplorer = entry.getKey();
            }
        }

        System.out.println("\nEl explorador con mas oro es " + topExplorer + " con " + maxGold + " piezas de oro.");

        sc.close();
    }
}
