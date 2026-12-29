<<<<<<< HEAD
void main(){

    System.out.println("Retornando");
}
=======
public class Main {
    public static void main (String[] args) {
        int[] numeros = {1,2,3,4,5,6,7,8,9};

        System.out.println("Numeros primos : ");
        for (int numero : numeros) {
            if (isCousin(numero)) {
                System.out.println("O numero: " + numero + " e primo");
            }
        }
    }
    public static boolean isCousin(int n) {
        if (n <= 1) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
           if (n % i == 0) return false;
        }
        return true;
    }
}
>>>>>>> 4b0f9b982dd9addf33d89d5130dba73c932f2aa5
