import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Elige tu personaje:");
        System.out.println("1. Guerrero");
        System.out.println("2. Explorador");
        int opcion = sc.nextInt();

        Jugador jugador;
        if (opcion == 1) {
            jugador = new Guerrero("Guerrero");
        } else {
            jugador = new Explorador("Explorador");
        }

        List<Enemigo> enemigos = new ArrayList<>();
        enemigos.add(new EnemigoNormal("Orco"));
        enemigos.add(new EnemigoJefe("Dragón"));

        Batalla batalla = new Batalla(jugador, enemigos);
        batalla.iniciar();
    }
}

