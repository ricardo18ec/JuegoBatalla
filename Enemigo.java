public abstract class Enemigo extends Combatiente {
    protected String tipo;

    public Enemigo(String nombre, int vida, int ataque, String tipo) {
        super(nombre, vida, ataque);
        this.tipo = tipo;
    }

    public abstract void habilidadEspecial(Combatiente objetivo);
}

