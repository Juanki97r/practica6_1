package daw;
public abstract class Producto {
    private int codigo;
    private double precio;
    private String descrp;
    private double iva;
    
    public Producto(int codigo, double precio, String descrp, double iva) {
        this.codigo = codigo;
        this.precio = precio;
        this.descrp = descrp;
        this.iva = iva;
    }
    

    public Producto() {
    }


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getDescrp() {
        return descrp;
    }

    public void setDescrp(String descrp) {
        this.descrp = descrp;
    }

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    @Override
    public String toString() {
        return "Producto [codigo=" + codigo + ", precio=" + precio + ", descrp=" + descrp + ", iva=" + iva + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + codigo;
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
        Producto other = (Producto) obj;
        if (codigo != other.codigo)
            return false;
        return true;
    }
    
}
