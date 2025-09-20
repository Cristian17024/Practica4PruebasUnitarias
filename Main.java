public class Main {
    public static void main(String[] args){
        Catalogo catalogo = new Catalogo();

        Pelicula pelicula1 = new Pelicula("Pacific Rim", "Guillermo del Toro", 2002, "Ciencia Ficcion", 2);
        Pelicula pelicula2 = new Pelicula("Transformers", "Michael Bay", 2009, "Accion", 3);
        Pelicula pelicula3 = new Pelicula("Avenger", "Rusos", 2022, "Superheroes", 2);

        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);
        catalogo.agregarPelicula(pelicula3);

        System.out.println("Peliculas en el catálogo:");
        catalogo.mostrarPeliculas();

        System.out.println("\nBuscando 'Pacific Rim':");
        catalogo.buscarPeliculaPorTitulo("Pacific Rim");

        System.out.println("\nBuscando 'Titanic':");
        catalogo.buscarPeliculaPorTitulo("Titanic");

        System.out.println("\nListado con toString:");
        System.out.println(catalogo);
    }
}
