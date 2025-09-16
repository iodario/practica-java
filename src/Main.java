import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        System.out.println("REPASO ARRAYLIST");

        //1) Qué es y cuándo usarlo
        //
        //ArrayList<E> es una lenguajes ordenada (por índice) que *admite duplicados* y null,
        // con acceso por índice amortizado e inserciones/eliminaciones en el medio.
        //
        //Úsalo cuando:
        //
        //Necesitás indexar y ordenar fácilmente.
        //Predomina lectura por índice y append al final.
        //No te preocupa tanto insertar/eliminar en el medio (costoso).
        //
        //Alternativas: LinkedList (mejor en inserciones/eliminaciones frecuentes en medio), Vector (legacy, sincronizado)

        //2)DECLARACION
        List <String> nombres = new ArrayList<>();
        List <Integer> numeros = new ArrayList<>(); //tambien valido, no tan usado

        //no siempre se usan String en un ArrayList. Lo que sucede es que en ejemplos introductorios es muy común usar cadenas de texto porque son fáciles de entender y mostrar.
        //En realidad, ArrayList<E> acepta cualquier tipo de objeto (la E es un parámetro de tipo genérico). Ejemplos en NOTION


        //3) OPERACIONES BASICAS CRUD

        //CREATE --------
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Beto");
        System.out.println(nombres); // [Ana, Luis]

        // Inserta "Beto" en el índice 1
        nombres.add(1, "Beto");
        System.out.println(nombres); // [Ana, Beto, Luis]

        nombres.add("a");
        System.out.println(nombres); //[Ana, Beto, Luis, Beto, a]

        //READ -----------------------------------------------------
        //Utilizamos funciones que tienen un return, por lo que hay que guardar lo que retornan en variables del mismo tipo
        String primero = nombres.getFirst();
        System.out.println("primero: " +primero);
        String segundo = nombres.get(1);
        System.out.println("segundo: " +segundo);
        int cantidad = nombres.size(); // cuenta la cantidad de elementos del arraylist
        System.out.println("cantidad: " + cantidad);
        boolean vacia = nombres.isEmpty(); // indica si el arrraylist esta vacio o no.
        System.out.println(" vacia ? : " + vacia);


        //UPDATE -------------------------------------------------
        nombres.set(4,"Luis Alberto");
        System.out.println(nombres); //[Ana, Beto, Luis, Beto, Luis Alberto]

        nombres.set(3, "Juan Carlos");
        System.out.println(nombres); //[Ana, Beto, Luis, Juan Carlos, Luis Alberto]

        //DELETE
        nombres.remove(1);  // por índice -> elimina "Beto" si esta en la posicion 1
        nombres.remove("Ana"); // elimina el elemento que coincide con el contenido del parametro

        System.out.println(nombres);

        //BUSQUEDA
        //Utilizamos funciones de tipo boolean para saber si contiene un elemento,
        //Utilizamos funciones de tipo int para buscar determinado indice segun un dato dado
        boolean esta = nombres.contains("Ana");
        System.out.println(esta); // false
        int buscaPos = nombres.indexOf("Luis Alberto");
        System.out.println(buscaPos); //2

        // LIMPIEZA, BORRADO DE DATOS
        nombres.clear();
        System.out.println(nombres);// []

        //NOTA IMPORTANTE: contains/indexOf usan equals. Si es tu clase (Material), implementá equals/hashCode correctamente (p. ej., por id).

        //4) RECORRIDOS DE ARRAYLIST
        ArrayList<String> lenguajes = new ArrayList<>();
        lenguajes.add("Java");
        lenguajes.add("Python");
        lenguajes.add("JavaScript");

        //usando FOR, tradicional con indices, se pueden modificar elementos
        System.out.println("FOR----------------");
        for (int i = 0; i < lenguajes.size(); i++) {
            System.out.println(lenguajes.get(i));
        }

        //FOR EACH, mas simple , no puedo modificar elementos
        System.out.println("FOR EACH----------------");
        for (String elemento : lenguajes) {
            System.out.println(elemento);
        }

        //ITERATOR, Permite eliminar elementos de forma segura durante la iteración.
        Iterator<String> iterador = lenguajes.iterator();
        while (iterador.hasNext()) {
            String elemento = iterador.next();
            System.out.println(elemento);
            // iterador.remove(); // Para eliminar elementos de forma segura
        }



    }
}
