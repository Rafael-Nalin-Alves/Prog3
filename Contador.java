package Aula2;


public class Contador {
    public static int totalObjetos = 0;

    public Contador(){
        totalObjetos += 1;

    }

    public static void mostrarTotal(){
        System.out.println(totalObjetos);
    }

    public static void main(String[] args) {
        Contador cont1 = new Contador();
        Contador cont2 = new Contador();
        Contador cont3 = new Contador();

        Contador.mostrarTotal(); // Imprime: 3


    }
}
