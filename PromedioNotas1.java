import java.util.Scanner;

public class PromedioNotas1 {

    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la primera nota: ");
        double n1 = entrada.nextDouble();

        System.out.print("Ingrese la segunda nota: ");
        double n2 = entrada.nextDouble();

        System.out.print("Ingrese la tercera nota: ");
        double n3 = entrada.nextDouble();

        double resultado = calcularPromedio(n1, n2, n3);

        System.out.println("El promedio es: " + resultado);
    }
}
