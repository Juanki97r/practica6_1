package daw;

public final class LibroPapel extends Libro implements SeEnvia {
    private int numPag;

    public LibroPapel(String isbn, int numPag) {
        super(isbn);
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
        
        System.out.println( toString() + " " + direccion);
    }
    
}
