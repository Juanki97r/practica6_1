package daw;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class MiTienda {
    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        Producto l1 = new LibroDigital(3, 5, "CIFI", 0.21, "597234", 450);
        Producto l2 = new LibroPapel(4, 21.99, "Policiaco", 0.21, "345789", 623);
        Producto r1 = new Pantalon(5, 35, "Skinny", 0.21, "Pull & Bear", "M");
        Producto r2 = new Pantalon(6, 39.99, "Fit", 0.21, "Adidas", "L");
        Producto m1 = new Musica(1, 15, "Reguetegon", 0.21, "Bad Bunny");
        Producto m2 = new Musica(2, 25, "Pop-Rock", 0.21, "Adele");
        // Todos los productos se crean siendo productos pero cada uno con sus atributos
        // distintos
        List<Producto> lista = new ArrayList<>();

        lista.add(l1);
        lista.add(l2);
        lista.add(r1);
        lista.add(r2);
        lista.add(m1);
        lista.add(m2);
        /*
         * Recorriendo la lista con un for each cada producto se imprimira dependiendo
         * que tipo de que subtipo sea
         * llamando a su toString que esta sobreescrito, esto es el polimorfismo de este
         * este metodo, actua de diferente manera
         * dependiendo de quien lo llama ya que es un metodo que esta definido para
         * todos los objetos cada uno a su manera
         */
        for (Producto p : lista) {
            if (p instanceof Ropa) {
                System.out.println("Este producto es ropa y contiente: " + p.toString());
            } else if (p instanceof Libro) {
                System.out.println("Este producto es un libro y contiene: " + p.toString());
            } else if (p instanceof Musica) {
                System.out.println("Este producto es musica y contiene: " + p.toString());
            }
        }

        System.out.println("------Despues de ordenarla por PRECIO------");

        // ordeno la lista por precio que es un double y la muestro
        Collections.sort(lista, (p1, p2) -> Double.compare(p1.getPrecio(), p2.getPrecio()));

        for (Producto p : lista) {
            System.out.println(p);
        }

        // ordeno la lista por código que es un int y la muestro
        Collections.sort(lista, (p1, p2) -> Integer.compare(p1.getCodigo(), p2.getCodigo()));

        for (Producto p : lista) {
            System.out.println(p);
        }

        System.out.println("------Despues de ordenarla por CODIOGO------");

        // realizo la busqueda binaria
        Producto productoAbuscar = new Producto() {

        };

        System.out.println("Introduce el codigo de un producto que exista (del 1 al 6)");
        int posicion = tec.nextInt();
        productoAbuscar.setCodigo(posicion);
        System.out.println("Esta en la posicion: " + Collections.binarySearch(lista, productoAbuscar,
                (p1, p2) -> Integer.compare(p1.getCodigo(), p2.getCodigo())));

        System.out.println("Introduce el codigo de un producto que no exista");
        posicion = tec.nextInt();
        productoAbuscar.setCodigo(posicion);
        System.out.println("Esta en la posicion: " + Collections.binarySearch(lista, productoAbuscar,
                (p1, p2) -> Integer.compare(p1.getCodigo(), p2.getCodigo())));

        // creo una lista de libros y guardo en ella los libros que estan en productos
        List<Libro> listaLibros = new ArrayList<>();

        for (Producto p : lista) {
            if (p instanceof Libro) {
                listaLibros.add((Libro) p); // Hay que hacer el casting explicito

            }
        }

        System.out.println("-------Libros sin ordenar----------");
        // muestro la lista de libros
        for (Libro libro : listaLibros) {
            System.out.println(libro.toString());
        }

        // ordeno por isbn y la muestro
        System.out.println("----Libros ordenado----------");
        Collections.sort(listaLibros, (libro1, libro2) -> libro1.getIsbn().compareTo(libro2.getIsbn()));
        for (Libro libro : listaLibros) {
            System.out.println(libro);
        }

        // compruebo que tipo de libro es y que cada uno hace su metodo
        for (Libro libro : listaLibros) {
            if (libro instanceof LibroDigital) {
                ((LibroDigital) libro).descargar(); // aqui se hace la conversion expolicita a libro digital

            } else if (libro instanceof LibroPapel) {
                ((LibroPapel) libro).enviar("Los Monaguillos"); // aqui se hace a libroPapel
            }
        }

        // uso el metodo contains para ver si la lista contiene el libro 1
        System.out.println(listaLibros.contains(l1));

        // El 15 
        List<SeEnvia> listaEnvios = new ArrayList<>();
        for (Producto p : lista) {
            if( p instanceof SeEnvia){
                listaEnvios.add((SeEnvia)p);
            }
        }

        //16
        
        for (SeEnvia envio : listaEnvios) {
            envio.enviar("Calle Real");
        }

        // recorro la lista de libros y ejecuto los metodos abstractos
        for (Libro l : listaLibros) {
            l.progresoLectura(); // aqui se esta dando el polimorfismo del metodo profresoLectura
        }
    }
}
