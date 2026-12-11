import java.util.Random;

public class Tablero_201900451 {

    int filas;
    int columnas;
    int numMinas;
    boolean[][] esMina;

    public Tablero_201900451(int filas, int columnas, int numMinas) {
        this.filas = filas;
        this.columnas = columnas;
        this.numMinas = numMinas;
        esMina = new boolean[filas][columnas];
        colocarMinas();
    }

    void colocarMinas() {
        Random rand = new Random();
        int puestas = 0;
        while (puestas < numMinas) {
            int f = rand.nextInt(filas);
            int c = rand.nextInt(columnas);
            if (!esMina[f][c]) {
                esMina[f][c] = true;
                puestas++;
            }
        }
    }

    void mostrarTablero() {
        System.out.println();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (esMina[i][j]) {
                    System.out.print("[*]");
                } else {
                    System.out.print("[ ]");
                }
            }
            System.out.println();
        }
    }
}
