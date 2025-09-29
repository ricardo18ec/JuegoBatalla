public class Explorador extends Jugador {
    public Explorador(String nombre) {
        super(nombre, 100, 20); // vida normal
        agregarItem(new Item("Poción grande", "cura", 4, 50));
        agregarItem(new Item("Elixir ataque", "buff", 2, 15));
    }
}

