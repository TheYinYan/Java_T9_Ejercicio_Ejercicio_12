public class Revista extends Publicacion {
    private int nrevista;

    public Revista(String codigo, String titulo, int anos, int nrevista) {
        super(codigo, titulo, anos);
        this.nrevista = nrevista;
    }

    public int getNrevista() {
        return nrevista;
    }

    @Override
    public String toString() {
        return String.format("ISBN: %s, título: %s, año de publicación: %d"
        , codigo, titulo, anos);
    }
}
