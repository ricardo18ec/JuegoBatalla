public class EnemigoJefe extends Enemigo {
    public EnemigoJefe(String nombre) {
        super(nombre, 150, 25, "Jefe");
    }

    @Override
    public void tomarTurno(Batalla batalla) {
        Combatiente jugador = batalla.getJugador();
        if (Math.random() < 0.5) {
            habilidadEspecial(jugador);
        } else {
            jugador.recibirDano(ataque);
            System.out.println(nombre + " ataca fuertemente a " + jugador.getNombre() + " con " + ataque + " de daño.");
        }
    }

    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDano(20);
        System.out.println(nombre + " lanza un hechizo oscuro a " + objetivo.getNombre() + " causando 20 de daño.");
    }

    public void habilidadExtra(Combatiente objetivo) {
        this.vida += 20;
        System.out.println(nombre + " se regenera y recupera 20 de vida.");
    }
}

