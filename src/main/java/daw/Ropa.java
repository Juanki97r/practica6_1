package daw;

public abstract class Ropa implements SeEnvia{
 private String marca;

 public Ropa(String marca) {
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

 
}