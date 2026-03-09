package daw;

public final class Musica extends Producto{
    private String grupo;

    public Musica(int codigo, double precio, String descrp, double iva, String grupo) {
        super(codigo, precio, descrp, iva);
        this.grupo = grupo;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    @Override
    public String toString() {
        return "Musica [grupo=" + grupo + "]";
    }
    
}
