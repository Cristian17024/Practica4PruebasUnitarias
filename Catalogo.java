import java.util.ArrayList;

public class Catalogo {

    private ArrayList<Pelicula> peliculas;

    public Catalogo() {
        peliculas = new ArrayList<>();
    }

    public void agregarPelicula(Pelicula pelicula){
        peliculas.add(pelicula);
    }

    // ✅ Método para test: cantidad de películas
    public int getNumeroPeliculas() {
        return peliculas.size();
    }

    // ✅ Método para test: obtener lista como String
    public String getPeliculas() {
        if (peliculas.isEmpty()) {
            return "El catálogo está vacío";
        }
        StringBuilder sb = new StringBuilder();
        for (Pelicula pelicula : peliculas) {
            sb.append(pelicula.getInformacion()).append("\n");
        }
        return sb.toString().trim();
    }

    // ✅ Modificado: devuelve String en lugar de imprimir
    public String buscarPeliculaPorTitulo(String titulo){
        for(Pelicula pelicula : peliculas){
            if(pelicula.getTitulo().equalsIgnoreCase(titulo)){
                return "Encontrada: " + pelicula.getInformacion();
            }
        }
        return "No se encontró la película con título: " + titulo;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(Pelicula pelicula : peliculas){
            sb.append(pelicula.toString()).append("\n");
        }
        return sb.toString().trim();
    }
}
