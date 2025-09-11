public class Challenge1 {

    public static void main(String[] args) {
        
        int[] favoriteIntegers = {7,13,77,100,5};

        System.out.print("Enteros originales: ");
        for (int i : favoriteIntegers) {
            System.out.print("-"+ i);
        }

        int firstInteger = favoriteIntegers[0];
        System.out.println("\nPrimer elemento: " + firstInteger);

        int lastInteger = favoriteIntegers[favoriteIntegers.length-1];
        System.out.println("Ultimo elemento: " + lastInteger);

        //Changing the value of the second element of the int array
        favoriteIntegers[1] = 55;

        System.out.print("Enteros despues de cambiar el segundo elemento: ");
        for (int i : favoriteIntegers) {
            System.out.print("-" + i);
        }
        System.out.println();
    }
}