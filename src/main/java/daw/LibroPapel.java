package daw;

public final class LibroPapel extends Libro implements SeEnvia {
    private int numPag;

    

    public LibroPapel(int codigo, double precio, String descrp, double iva, String isbn, int numPag) {
        super(codigo, precio, descrp, iva, isbn);
        this.numPag = numPag;
    }

    public int getNumPag() {
        return numPag;
    }

    public void setNumPag(int numPag) {
        this.numPag = numPag;
    }

    @Override
    public String toString() {
        return "LibroPapel [numPag=" + numPag + "]";
    }

    @Override
    public void enviar(String direccion) {
        
        System.out.println( toString() + "Se envia a: " + direccion);
    }

    @Override
    public void progresoLectura() {
       System.out.println("En el libro de papel el progreso se mide por páginas");
    }
    
}
