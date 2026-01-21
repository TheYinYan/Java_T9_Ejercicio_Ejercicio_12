public class Libro extends Publicacion implements Prestable {
    private boolean prestado;

    public Libro(String codigo, String titulo, int anos) {
        super(codigo, codigo, anos);
        prestado = false;
    }

    @Override
    public void presta() {
        if (prestado) {
            System.out.println("Lo siento, ese libro ya está prestado.");
        } else {
            prestado = true;
        }
    }

    @Override
    public void devuelve() {
        if (prestado = false) {
            System.out.println("Ese libro no esta prestado");
        } else {
            prestado = false;
        }
    }

    @Override
    public boolean estaPrestado() {
        return prestado;
    }

    @Override
    public String toString() {
        return String.format("ISBN: %s, título: %s, año de publicación: %d, %s"
        , codigo, titulo, anos, (prestado) ? "(prestado)" : "(no prestado)");
    }
}
