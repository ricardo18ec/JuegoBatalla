import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jugador extends Combatiente {
    private List<Item> inventario;

    public Jugador(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
        this.inventario = new ArrayList<>();
    }

    public void agregarItem(Item item) {
        inventario.add(item);
    }

    @Override
    public void tomarTurno(Batalla batalla) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nTurno de " + nombre);
        System.out.println("1. Atacar enemigo");
        System.out.println("2. Usar ítem");
        int opcion = sc.nextInt();

        if (opcion == 1) {
            Combatiente enemigo = batalla.getEnemigoVivo();
            if (enemigo != null) {
                enemigo.recibirDano(ataque);
                System.out.println(nombre + " ataca a " + enemigo.getNombre() + " por " + ataque + " de daño.");
            }
        } else if (opcion == 2 && !inventario.isEmpty()) {
            Item item = inventario.remove(0);
            item.usar(this);
        } else {
            System.out.println("Acción no válida.");
        }
    }
}

