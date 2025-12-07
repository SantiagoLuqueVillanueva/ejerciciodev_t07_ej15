public class App {
    public static void main(String[] args) throws Exception {
        int[] indice = new int[10];

        for (int i = 0; i < indice.length; i++) {
            indice[i] = i + 1;
            System.out.print(indice[i] + " ");
        }
        System.out.println();

        int[] ocupacion = new int[10];

        for (int i = 0; i < ocupacion.length; i++) {
            ocupacion[i] = (int) (Math.random() * 5);
            System.out.print(ocupacion[i] + " ");
        }

        System.out.println();

        int numero = 0;

        while (numero != -1) {
            System.out.println();
            numero = Integer
                    .parseInt(System.console().readLine("¿Cuantos son? (Introduzca -1 para salir del programa): "));
            int contador = 0;

            for (int i = 0; i < ocupacion.length; i++) {
                if (ocupacion[i] == 0 && contador < 1) {
                    ocupacion[i] = ocupacion[i] + numero;
                    contador++;
                }
            }
            if (contador == 0) {
                for (int i = 0; i < ocupacion.length; i++) {
                    int cuenta = ocupacion[i] + numero;
                    if (cuenta <= 4 && contador < 1) {
                        ocupacion[i] = numero + ocupacion[i];
                        contador++;
                    }
                }
            }
            if (contador == 0) {
                System.out.println("-> Lo siento, no hay hueco.");
            }
            for (int i = 0; i < ocupacion.length; i++) {
                System.out.print(ocupacion[i] + " ");
            }
            System.out.println();
        }
    }
}
