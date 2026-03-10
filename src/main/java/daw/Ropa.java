package daw;

public abstract class Ropa extends Producto implements SeEnvia,  Comparable<Ropa>{
 private String marca;

 

 public Ropa(int codigo, double precio, String descrp, double iva, String marca) {
   super(codigo, precio, descrp, iva);
   this.marca = marca;
}

 public String getMarca() {
    return marca;
 }

 public void setMarca(String marca) {
    this.marca = marca;
 }

 @Override
 public String toString() {
    return "Ropa [marca=" + marca + "]";
 }

 @Override
public int compareTo(Ropa arg0) {
   return this.marca.compareTo(arg0.marca);
}

 @Override
    public void enviar(String direccion) {
       System.out.println(toString() + " " + direccion);
    }
 
}