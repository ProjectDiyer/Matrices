import java.util.Scanner;

public class matrices {


    public static void main(String[] args) {
        int[][] matrizA = new int[2][3];
        int[][] matrizB = new int[2][3];

        completarMatrices(matrizA, 1);
        completarMatrices(matrizB, 2 );

        sumaMatriz(matrizA, matrizB);
        restaMatriz(matrizA, matrizB);
        multiplicacionMatriz(matrizA, matrizB);

        int[][] matrizSuma = sumaMatriz(matrizA, matrizB);
        int[][] matrizResta = restaMatriz(matrizA, matrizB);
        int[][] matrizMultiplicacion = multiplicacionMatriz(matrizA, matrizB);

        System.out.println("--------------------------------");
        System.out.println("Matriz A:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizA[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Matriz B:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizB[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("--------------------------------");

        mostrarResultado(matrizSuma, "suma");
        mostrarResultado(matrizResta, "resta");
        mostrarResultado(matrizMultiplicacion, "multiplicación");

    }

    public static void completarMatrices(int[][] matriz, int numMatriz) {

        int i;
        int j;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Completando la matriz " + numMatriz + ":");

        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                System.out.print("Ingrese el valor para la posición [" + i + "][" + j + "]: ");
                int valor = scanner.nextInt();
                matriz[i][j] = valor;
            }
        }
    }

    public static int[][] sumaMatriz(int[][] matrizA, int[][] matrizB) {
        int[][] matrizSuma = new int[2][3];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                matrizSuma[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }
        return matrizSuma;
    }   

    public static int[][] restaMatriz(int[][] matrizA, int[][] matrizB) {
        int[][] matrizResta = new int[2][3];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                matrizResta[i][j] = matrizA[i][j] - matrizB[i][j];
            }
        }
        return matrizResta;
    }
    
    
    public static int[][] multiplicacionMatriz(int[][] matrizA, int[][] matrizB) {
        int[][] matrizMultiplicacion = new int[2][3];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                matrizMultiplicacion[i][j] = matrizA[i][j] * matrizB[i][j];
            }
        }
        return matrizMultiplicacion;
    }

    public static void mostrarResultado(int[][] matrizResultado, String operacion) {

        System.out.println("Resultado de la " + operacion + ":");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizResultado[i][j] + " ");
            }
            System.out.println();
        }
    }
}
