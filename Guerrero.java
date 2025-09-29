public class Guerrero extends Jugador {
    public Guerrero(String nombre) {
        super(nombre, 150, 30); // más vida y ataque
        agregarItem(new Item("Poción pequeña", "cura", 2, 30));
    }
}

