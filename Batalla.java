import java.util.ArrayList;
import java.util.List;

public class Batalla {
    private Jugador jugador;
    private List<Enemigo> enemigos;
    private List<Accion> historial;

    public Batalla(Jugador jugador, List<Enemigo> enemigos) {
        this.jugador = jugador;
        this.enemigos = enemigos;
        this.historial = new ArrayList<>();
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Combatiente getEnemigoVivo() {
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) return e;
        }
        return null;
    }

    public void iniciar() {
        System.out.println("¡Comienza la batalla!");
        while (jugador.estaVivo() && enemigos.stream().anyMatch(Enemigo::estaVivo)) {
            jugador.tomarTurno(this);
            for (Enemigo e : enemigos) {
                if (e.estaVivo()) e.tomarTurno(this);
            }
            mostrarEstado();
        }

        if (jugador.estaVivo()) {
            System.out.println("¡El jugador ha ganado!");
        } else {
            System.out.println("Los enemigos han vencido.");
        }
    }

    public void registrarAccion(Accion a) {
        historial.add(a);
        if (historial.size() > 3) {
            historial.remove(0);
        }
    }

    public void mostrarEstado() {
        System.out.println("\n--- Estado de la batalla ---");
        System.out.println(jugador.getNombre() + " (Vida: " + jugador.getVida() + ")");
        for (Enemigo e : enemigos) {
            System.out.println(e.getNombre() + " (Vida: " + e.getVida() + ")");
        }
    }
}
