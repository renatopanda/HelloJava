import java.util.Scanner;

/**
 * Ex08_Triangulo.java
 * -------------------
 * Ficha 02 - Exercise 8: Triangle classification by sides
 *
 * Equilateral: all 3 sides equal
 * Isosceles:   exactly 2 sides equal
 * Scalene:     all sides different
 * Not a valid triangle: a + b > c must hold for all combinations
 *
 * Compile: javac Ex08_Triangulo.java
 * Run:     java Ex08_Triangulo
 */
public class Ex08_Triangulo {

    static Scanner keyb = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Lado a: ");
        double a = Double.parseDouble(keyb.nextLine());

        System.out.print("Lado b: ");
        double b = Double.parseDouble(keyb.nextLine());

        System.out.print("Lado c: ");
        double c = Double.parseDouble(keyb.nextLine());

        System.out.println(classificarTriangulo(a, b, c));
    }

    static String classificarTriangulo(double a, double b, double c) {
        // Check triangle validity (triangle inequality)
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Não forma um triângulo válido.";
        }
        if (a == b && b == c) {
            return "Triângulo Equilátero (todos os lados iguais).";
        } else if (a == b || b == c || a == c) {
            return "Triângulo Isósceles (dois lados iguais).";
        } else {
            return "Triângulo Escaleno (todos os lados diferentes).";
        }
    }
}
