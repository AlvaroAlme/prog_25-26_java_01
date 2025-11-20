import es.ieslosalbares.utils.Calculator;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Esta es la clase principal de la calculadora.
 * Guarda informacion sobre la logica de datos de entrada, el menu y las validaciones.
 * Debe usarse un unico objeto Scanner y un unico objeto Calculator, que es proporcionado por el enunciado del ejercicio.
 */

public class Main {
    /**
     * Objeto Scanner unico para toda la aplicacion
     */
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Objeto Calculator
     */
    private final Calculator calculadora = new Calculator();

    /**
     * Funcion que muestra el titulo de la aplicacion
     */
    public void showTitle() {
        IO.println(" === Calculadora básica avanzada ===");
    }

    /**
     * Funcion que muestra el menú principal
     * Usa una unica sentencia para mostrar el menu completoi
     *
     *
     */
    public void showMenu() {
        IO.println("=== Menu === \n" +
                "1. Suma\n" +
                "2. Resta\n" +
                "3. Divide\n" +
                "4. Multiplicar\n" +
                "5. Salir\n");
    }

    /**
     * Funcion que solicita y valida un numero entero por teclado
     * Se hace cargo de las excepciones producidas
     *
     * @return numero entero si es valido o null si ocurre una excepcion
     */
    public Integer getInteger() {
            try {
                return scanner.nextInt();

            } catch (InputMismatchException e) {
                IO.println("Error. Introduzca un numero entero.");
                return null;


            } catch (Exception e) {
                IO.println("Error." + e.getClass().getName() + ":" + e.getMessage());
                return null;

            }
        }


    /**
     * Funcion que muestra por pantalla un texto
     * Utiliza la funcion getInteger()
     *
     * @return un numero o null
     */
    public Integer getOption() {
        IO.println("Elija una opción: ");
        return getInteger();
    }


    /**
     * Funcion que solicita y valida un numero decimal
     * Se hace cargo de las excepciones producidas
     *
     * @return numero decimal si es valido o null si atrapa una excpecion
     */
    public Double getDouble() {
        try {
            return scanner.nextDouble();
        } catch (InputMismatchException e) {
            IO.println("Error. Introduzca un numero decimal.");
            return null;
        } catch (Exception e) {
            IO.println("Error." + e.getClass().getName() + ":" + e.getMessage());
            return null;
        }
    }

    /**
     * Funcion que solicita al usuario un numero usando getDouble()
     *
     * @return un numero decimal si es valido o null si ocurre una excepcion
     */
    public Double getNumber() {
        IO.println("Elija un numero: ");
        return getDouble();
    }


    /**
     * Funcion main que ejecuta
     */
    void main() {

        Main app = new Main();
        app.showTitle();
        boolean condicion = true;

        while (condicion) {
            app.showMenu();
            Integer opcion = app.getOption();

            if(opcion == null) continue;
            if(opcion <1 || opcion > 5){
                IO.println("Opcion no valida. (" + opcion + "). Introduzca un valor entre 1 y 5" );
                continue;
            }
            if (opcion == 5) {
                IO.println("Programa finalizado.");
                break;
            }

            Double valor1 = app.getNumber();
            if(valor1 == null) continue;
            Double valor2 = app.getNumber();
            if(valor2 == null) continue;

            Double resultado = null;
            app.calculadora.setA(valor1);
            app.calculadora.setB(valor2);

            try{
                switch (opcion) {
                    case 1: resultado = app.calculadora.add();
                        break;
                    case 2: resultado = app.calculadora.subtract();
                        break;
                    case 3: resultado = app.calculadora.divide();
                        break;
                    case 4: resultado = app.calculadora.multiply();
                        break;
                    case 5:
                        break;

                };
                if(resultado.isNaN()){
                    IO.println("Operacion aritmetica no definida.");
                } else if(resultado.isInfinite()){
                    IO.println("El numero calculado supera el valor maximo representable");
                } else {
                    IO.println("Resultado: " + resultado);
                }
            } catch (Exception e){
                IO.println("Error." + e.getClass() + ":" +  e.getMessage());
            }
        }

        app.scanner.close();

    }
}
