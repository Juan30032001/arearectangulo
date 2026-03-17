/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arearectangulo;
import java.util.Scanner;

/**
 * Programa para calcular el área de un rectángulo
 * Utiliza una función con parámetros y retorno de valor
 * @author juanf
 */
public class Arearectangulo {

    public static void main(String[] args) {
        // Solicitar datos al usuario
        try (Scanner scanner = new Scanner(System.in)) {
            // Solicitar datos al usuario
            System.out.print("Ingresa la base del rectángulo (unidades): ");
            double base = scanner.nextDouble();
            
            System.out.print("Ingresa la altura del rectángulo (unidades): ");
            double altura = scanner.nextDouble();
            
            // Llamada a la función con parámetros
            double areaCalculada = calcularAreaRectangulo(base, altura);
            
            // Mostrar resultado en pantalla
            System.out.printf("El área del rectángulo es: %.2f unidades cuadradas%n", areaCalculada);
            scanner.close();
        }
    }

    /**
     * Función que calcula el área de un rectángulo
     * @param base Valor numérico de la base del rectángulo
     * @param altura Valor numérico de la altura del rectángulo
     * @return Área calculada (base * altura) como valor double
     */
    public static double calcularAreaRectangulo(double base, double altura) {
        // Validación básica (evitar valores negativos)
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException("La base y la altura deben ser valores positivos.");
        }
        return base * altura; // Retorno del valor calculado
    }
}