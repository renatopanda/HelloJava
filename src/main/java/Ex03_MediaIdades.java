import java.util.Scanner;

/**
 * Ex03_MediaIdades.java
 * ---------------------
 * Ficha 02 - Exercise 3: Average of 3 ages
 *
 * Compile: javac Ex03_MediaIdades.java
 * Run:     java Ex03_MediaIdades
 */
public class Ex03_MediaIdades {

    static Scanner keyb = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Idade da 1ª pessoa: ");
        int idade1 = Integer.parseInt(keyb.nextLine());

        System.out.print("Idade da 2ª pessoa: ");
        int idade2 = Integer.parseInt(keyb.nextLine());

        System.out.print("Idade da 3ª pessoa: ");
        int idade3 = Integer.parseInt(keyb.nextLine());

        double media = (idade1 + idade2 + idade3) / 3.0;
        System.out.printf("Média de idades: %.2f anos%n", media);
    }
}
