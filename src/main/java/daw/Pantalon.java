package daw;

public final class Pantalon extends Ropa{
    private String talla;

    public Pantalon(String marca, String talla) {
        super(marca);
        this.talla = talla;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    @Override
    public String toString() {
        return "Pantalon [talla=" + talla + "]";
    }

    @Override
    public void enviar(String direccion) {
       System.out.println(toString() + " " + direccion);
    }
    
}
