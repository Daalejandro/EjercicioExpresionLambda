package expreiones.lambda;

import java.util.function.Function;

public class EjercicioExpresionesLambda {
    public static void main(String[] args) {

        Function<String, String> limpiarYMayusculas =
                frase -> frase.replaceAll("[ ,\\.]", "").toUpperCase();

        String texto = "Ejercicio de pruebas de implementacion de Expresiones lambda";
        String result = limpiarYMayusculas.apply(texto);

        System.out.println("Original: " + texto);
        System.out.println("Transformado: " + result);



    }
}
