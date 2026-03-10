package daw;

public final class LibroDigital extends Libro implements SeDescarga{
    private int numKBytes;

   

    public LibroDigital(int codigo, double precio, String descrp, double iva, String isbn, int numKBytes) {
        super(codigo, precio, descrp, iva, isbn);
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
        System.out.println("http://Juan_Carlos_Redondo_Rodriguez.daw/ "+this.hashCode());
    }

    @Override
    public void progresoLectura() {
       System.out.println("En el libro digital el progreso se mide en posicion ");
    }
    
}
