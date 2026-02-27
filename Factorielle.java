import java.util.Scanner;

public class Factorielle {
    public static void main(String[] args) {
        int num;
        long factorielle = 1;
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un nombre entier : ");
        num = scanner.nextInt();
        
        if (num < 0) {
            System.out.println("La factorielle n'est pas définie pour les nombres négatifs.");
        } else {
            for (int i = 1; i <= num; i++) {
                factorielle *= i;
            }
            System.out.println("La factorielle de " + num + " est : " + factorielle);
        }
        
        scanner.close();
    }
}
