package repaso;

public class Repaso {
    public static void main(String[] args) {
        // Declarar e inicializar un array
        int[] numeros = {5, 10, 15, 20, 25};

        // Acceder a un elemento
        System.out.println("El primer elemento es: " + numeros[0]);

        // Cambiar un valor
        numeros[2] = 99;

        // Recorrer con for normal
        System.out.println("Recorriendo con for clásico:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }

        // Recorrer con for-each
        System.out.println("Recorriendo con for-each:");
        for (int num : numeros) {
            System.out.println("Valor: " + num);
        }
        
    }
}
