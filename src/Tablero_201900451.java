import java.util.Random;

public class Tablero_201900451 {

    int filas;
    int columnas;
    int numMinas;
    boolean[][] esMina;
    int[][] adyacentes;

    public Tablero_201900451(int filas, int columnas, int numMinas) {
        this.filas = filas;
        this.columnas = columnas;
        this.numMinas = numMinas;
        esMina = new boolean[filas][columnas];
        adyacentes = new int[filas][columnas];
        colocarMinas();
        calcularAdyacentes();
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

    void calcularAdyacentes() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!esMina[i][j]) {
                    int cuenta = 0;
                    for (int di = -1; di <= 1; di++) {
                        for (int dj = -1; dj <= 1; dj++) {
                            if (di == 0 && dj == 0) continue;
                            int ni = i + di;
                            int nj = j + dj;
                            if (ni >= 0 && ni < filas && nj >= 0 && nj < columnas) {
                                if (esMina[ni][nj]) cuenta++;
                            }
                        }
                    }
                    adyacentes[i][j] = cuenta;
                }
            }
        }
    }

    void mostrarTablero() {
        System.out.println();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (esMina[i][j]) {
                    System.out.print("[*]");
                } else if (adyacentes[i][j] == 0) {
                    System.out.print("[ ]");
                } else {
                    System.out.print("[" + adyacentes[i][j] + "]");
                }
            }
            System.out.println();
        }
    }

    void mostrarTableroOculto() {
        System.out.println();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("[X]");
            }
            System.out.println();
        }
    }
}
