public class EnemigoNormal extends Enemigo {
    public EnemigoNormal(String nombre) {
        super(nombre, 80, 15, "Normal");
    }

    @Override
    public void tomarTurno(Batalla batalla) {
        Combatiente jugador = batalla.getJugador();
        jugador.recibirDano(ataque);
        System.out.println(nombre + " ataca a " + jugador.getNombre() + " con " + ataque + " de daño.");
    }

    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDano(10);
        System.out.println(nombre + " envenena a " + objetivo.getNombre() + " causando 10 de daño.");
    }
}

