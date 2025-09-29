public class Item {
    private String nombre;
    private String efecto;
    private int cantidad;
    private int valor;

    public Item(String nombre, String efecto, int cantidad, int valor) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.cantidad = cantidad;
        this.valor = valor;
    }

    public void usar(Combatiente objetivo) {
        if (cantidad > 0) {
            cantidad--;
            if (efecto.equals("cura")) {
                objetivo.recibirDano(-valor); // daño negativo = curar
                System.out.println(nombre + " cura a " + objetivo.getNombre() + " por " + valor);
            } else if (efecto.equals("buff")) {
                objetivo.ataque += valor;
                System.out.println(nombre + " aumenta ataque de " + objetivo.getNombre() + " por +" + valor);
            }
        } else {
            System.out.println("No quedan " + nombre);
        }
    }
}

