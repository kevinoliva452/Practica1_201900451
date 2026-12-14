import java.util.Random;

public class Tablero_201900451 {

    int filas;
    int columnas;
    int numMinas;
    boolean[][] esMina;
    int[][] adyacentes;
    boolean[][] descubierto;

    public Tablero_201900451(int filas, int columnas, int numMinas) {
        this.filas = filas;
        this.columnas = columnas;
        this.numMinas = numMinas;
        esMina = new boolean[filas][columnas];
        adyacentes = new int[filas][columnas];
        descubierto = new boolean[filas][columnas];
        colocarMinas();
        calcularAdyacentes();
    }

    public void colocarMinas() {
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

    public void calcularAdyacentes() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!esMina[i][j]) {
                    int cuenta = 0;
                    for (int di = -1; di <= 1; di++) {
                        for (int dj = -1; dj <= 1; dj++) {
                            if (di != 0 || dj != 0){
                            int ni = i + di;
                            int nj = j + dj;
                            if (ni >= 0 && ni < filas && nj >= 0 && nj < columnas) {
                                if (esMina[ni][nj]){
                                    cuenta++;
                                }
                            }
                        }
                        }
                    }
                    adyacentes[i][j] = cuenta; // valor de minas vecinas en la posicion actual de los primeros for que recorrend las posiciones de la matriz
                }
            }
        }
    }

    public void mostrarTablero() {
        System.out.println();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (descubierto[i][j]) {
                    if (esMina[i][j]) {
                        System.out.print("[*]");
                    } else if (adyacentes[i][j] == 0) {
                        System.out.print("[ ]");
                    } else {
                        System.out.print("[" + adyacentes[i][j] + "]");
                    }
                } else {
                    System.out.print("[X]");
                }
               // System.out.println();
            }
          System.out.println();
        }
    }

    public void mostrarTableroCompleto() {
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

    public boolean voltear(int f, int c) {
        if (f < 0 || f >= filas || c < 0 || c >= columnas) {
             return false;
        }
        if (descubierto[f][c]){
            return false;
        }
         descubierto[f][c] = true;
        if (!esMina[f][c]) {
            abrirCamino(f, c);
        }
        return true;
    }

    public void abrirCamino(int f, int c) {
        int[] dFila = {-1, 1, 0, 0};
        int[] dCol  = {0, 0, -1, 1};
        for (int d = 0; d < 4; d++) {
            int ni = f + dFila[d];
            int nj = c + dCol[d];
            if (ni >= 0 && ni < filas && nj >= 0 && nj < columnas) {
                if (!descubierto[ni][nj] && !esMina[ni][nj]) {
                    descubierto[ni][nj] = true;
                    if (adyacentes[ni][nj] == 0) {
                        abrirCamino(ni, nj);
                    }
                }
            }
        }
    }

    public boolean esMina(int f, int c) {
        return esMina[f][c];
    }

    public boolean verificarVictoria() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!esMina[i][j] && !descubierto[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
