public abstract class Combatiente {
    protected String nombre;
    protected int vida;
    protected int ataque;

    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }

    public void recibirDano(int d) {
        vida = Math.max(0, vida - d);
    }

    public boolean estaVivo() { return vida > 0; }

    public abstract void tomarTurno(Batalla batalla);
}

