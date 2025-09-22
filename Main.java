import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Cuadrado");
        System.out.println("2. Círculo");
        System.out.print("Elija opción: ");
        int opcion = sc.nextInt();
        sc.nextLine(); 

        Figura figura;

        if (opcion == 1) {
            System.out.print("Ingrese el lado: ");
            String lado = sc.nextLine();
            figura = new Cuadrado(lado);
        } else {
            System.out.print("Ingrese el radio: ");
            String radio = sc.nextLine();
            figura = new Circulo(radio);
        }

        figura.mostrarInfo();
        sc.close();
    }
}