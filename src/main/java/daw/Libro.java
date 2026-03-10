package daw;

import java.util.Collection;
import java.util.Collections;

public abstract class Libro extends Producto implements Comparable<Libro> {
    private String isbn;

    

    public Libro(int codigo, double precio, String descrp, double iva, String isbn) {
        super(codigo, precio, descrp, iva);
        this.isbn = isbn;
    }

    public abstract void progresoLectura();

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return "Libro [isbn=" + isbn + "]";
    }

    @Override
    public int compareTo(Libro arg0) {
        return this.isbn.compareTo(arg0.isbn);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((isbn == null) ? 0 : isbn.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Libro other = (Libro) obj;
        if (isbn == null) {
            if (other.isbn != null)
                return false;
        } else if (!isbn.equals(other.isbn))
            return false;
        return true;
    }
    
}
