package clases;

public class Algoritmos {

    public static boolean esPar(int numero) {    
        return numero % 2 == 0;
    }

    public static boolean esPrimo(int numero) {     
        if (numero <= 1) return false;

        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static String stringEnReversa(String reversa) {
        String stringEnReversa = "";
        for (int i = reversa.length() -1; i >= 0; i--) {
            stringEnReversa += reversa.charAt(i);
        }
        return stringEnReversa;
    }

    public static String esPalindromo(String palindromoString) {
        boolean esPalindromo = true;

        for (int i = 0; i < palindromoString.length() / 2; i++) {
            if (palindromoString.charAt(i) != palindromoString.charAt(palindromoString.length() - 1 - i)) {
                esPalindromo = false;
                break;
            }
        }

        return ("¿Es un palindromo?" + esPalindromo);
    }

    public static String secuenciaFizzBuzz(int numeroFizz) {
    String resultado = "";

    for (int i = 1; i <= numeroFizz; i++) {

        if (i % 3 == 0 && i % 5 == 0) {
            resultado += "FizzBuzz";
        } else if (i % 3 == 0) {
            resultado += "Fizz";
        } else if (i % 5 == 0) {
            resultado += "Buzz";
        } else {
            resultado += i;
        }

        if (i != numeroFizz) { 
            resultado += " ";
        }
    }

    return resultado;
}

    public static void main(String[] args) {
        System.out.println(esPrimo(2));              
        System.out.println(esPrimo(6));              
        System.out.println(esPar(6));                
        System.out.println(esPar(3));                
        System.out.println(stringEnReversa("Está dificil")); 
        System.out.println(esPalindromo("paralelepipedo")); 
        System.out.println(esPalindromo("reconocer")); 
        System.out.println(secuenciaFizzBuzz(15));    
    }
}