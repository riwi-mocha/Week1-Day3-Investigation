import java.util.ArrayList;
import java.util.HashMap;

public class Challenge4 {
    

    public static void main(String[] args) {
        
        int[] secretCodes = {12,45,78};
        ArrayList<String> explorerNames = new ArrayList<>();

        explorerNames.add("Johan");
        explorerNames.add("Cristiano");
        explorerNames.add("Messi");

        HashMap<String,Integer> amountMoneyPerExplorer = new HashMap<>();

        amountMoneyPerExplorer.put(explorerNames.get(0), 1000);
        amountMoneyPerExplorer.put(explorerNames.get(1), 2000);
        amountMoneyPerExplorer.put(explorerNames.get(2), 3000);

        String nameMostMoney = "";
        int quantityMostMoney = 0;

        for (var entry : amountMoneyPerExplorer.entrySet()) {
            if(entry.getValue()>quantityMostMoney){
                quantityMostMoney=entry.getValue();
                nameMostMoney=entry.getKey();
            }

        }

        System.out.println("El explorador con mas dinero es: " + nameMostMoney + ", con $" + quantityMostMoney);


    }

}
