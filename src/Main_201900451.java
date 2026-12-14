import java.util.Scanner;

public class Main_201900451 {

    Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        new Main_201900451().iniciar();
    }

    public void iniciar() {
        mostrarPantallainicial();
        System.out.println("desea jugar? Si escriba (Y) no escriba (N)");
        String confirm = lector.nextLine().trim().toUpperCase();
            if(confirm.equals("Y")){
        boolean salir = false;
        while (!salir) {
            salir = mostrarMenuPrincipal();
        }
        }else{
        System.out.println("Hasta pronto!");
        }
    }

                

    public void mostrarPantallainicial() {
        System.out.println("Kevin Alejandro Oliva Rodriguez");
        System.out.println("201900451");
        System.out.println("IPC1 \"A\" Practica 1");
        System.out.println("BUSCAMINAS!!!!");
        System.out.println();
        System.out.print("Presione Enter para continuar...");
    }

    public boolean mostrarMenuPrincipal() {
        System.out.println("--------------------------------------------------");
        System.out.println("                  BUSCAMINAS!!!");
        System.out.println("             1. Principiante");
        System.out.println("             2. Intermedio");
        System.out.println("             3. Experto");
        System.out.println("             4. Salir");
        System.out.println("--------------------------------------------------");
        System.out.print("Ingrese Opcion: ");
        String opcion = lector.nextLine().trim();
        switch (opcion) {
            case "1":
                jugar(4, 4, 4);
                break;
            case "2":
                jugar(6, 6, 8);
                break;
            case "3":
                jugar(8, 8, 12);
                break;
            case "4":
                return true;
            default:
                System.out.println("Opcion no valida. Intente de nuevo.");
        }
        return false;
    }

    public void jugar(int filas, int columnas, int minas) {
        Tablero_201900451 tablero = new Tablero_201900451(filas, columnas, minas);
        boolean termino = false;
        while (!termino) {
            tablero.mostrarTablero();
            System.out.println("--------------------------------------------------");
            System.out.print("Opcion (V=Voltear, R=Reiniciar, S=Salir): ");
            String op = lector.nextLine().trim().toUpperCase();
            if (op.equals("V")) {
                System.out.print("Fila,Columna: ");
                String coord = lector.nextLine().trim();
                String[] partes = coord.split(",");
                int f = Integer.parseInt(partes[0]) - 1;
                int c = Integer.parseInt(partes[1]) - 1;
                System.out.print("Desea aceptar los datos? (Y/N): ");
                String confirm = lector.nextLine().trim().toUpperCase();
                if (confirm.equals("Y")) {
                    tablero.voltear(f, c);
                    if (tablero.esMina(f, c)) {
                        tablero.mostrarTableroCompleto();
                        System.out.println("PISASTE UNA MINA! PERDISTE :(");
                        termino = true;
                    } else if (tablero.verificarVictoria()) {
                        tablero.mostrarTablero();
                        System.out.println("GANASTE! TODAS LAS MINAS EVITADAS :)");
                        termino = true;
                    }
                }
            } else if (op.equals("R")) {
                tablero = new Tablero_201900451(filas, columnas, minas);
            } else if (op.equals("S")) {
                termino = true;
            }
        }
    }
}
