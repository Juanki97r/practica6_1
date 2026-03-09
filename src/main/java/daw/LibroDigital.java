package daw;

public final class LibroDigital extends Libro implements SeDescarga{
    private int numKBytes;

    public LibroDigital(String isbn, int numKBytes) {
        super(isbn);
        this.numKBytes = numKBytes;
    }

    public int getNumKBytes() {
        return numKBytes;
    }

    public void setNumKBytes(int numKBytes) {
        this.numKBytes = numKBytes;
    }

    @Override
    public String toString() {
        return "LibroDigital [numKBytes=" + numKBytes + "]";
    }

    @Override
    public void descargar() {
        System.out.println("http://Juan_Carlos_Redondo_Rodriguez.daw/"+hashCode());
    }
    
}
