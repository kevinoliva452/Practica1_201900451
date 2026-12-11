import java.util.Scanner;

public class Main_201900451 {

    static Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarPantallainicial();
        lector.nextLine();
        boolean salir = false;
        while (!salir) {
            salir = mostrarMenuPrincipal();
        }
        System.out.println("Hasta pronto!");
    }

    public static void mostrarPantallainicial() {
        System.out.println("Kevin Alejandro Oliva Rodriguez");
        System.out.println("201900451");
        System.out.println("IPC1 \"A\" Practica 1");
        System.out.println("BUSCAMINAS!!!!");
        System.out.println();
        System.out.print("Presione Enter para continuar...");
    }

    public static boolean mostrarMenuPrincipal() {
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

    static void jugar(int filas, int columnas, int minas) {
        Tablero_201900451 tablero = new Tablero_201900451(filas, columnas, minas);
        tablero.mostrarTableroOculto();
    }
}
