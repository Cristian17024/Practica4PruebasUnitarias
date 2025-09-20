public class Pelicula {
    private String titulo;
    private String director;
    private int añoDeEstreno;
    private String genero;
    private int duracion; // minutos

    public Pelicula(String titulo, String director, int añoDeEstreno, String genero, int duracion){
        this.titulo = titulo;
        this.director = director;
        this.añoDeEstreno = añoDeEstreno;
        this.genero = genero;
        this.duracion = duracion;
    }

    public boolean esClasica(){
        int añoActual = 2025;
        int antiguedad = añoActual - añoDeEstreno;
        return antiguedad >= 25;
    }

    public String getInformacion(){
        return "Título: " + titulo +
               ", Director: " + director +
               ", Año: " + añoDeEstreno +
               ", Género: " + genero +
               ", Duración: " + duracion + " min";
    }

    @Override
    public String toString(){
        return "INFORMACIÓN DE LA PELÍCULA -> " + 
               "Título: " + titulo +
               ", Director: " + director +
               ", Año: " + añoDeEstreno +
               ", Género: " + genero +
               ", Duración: " + duracion + " min";
    }

    // ✅ Getters necesarios para los tests
    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public int getAñoEstreno() {
        return añoDeEstreno;
    }

    public String getGenero() {
        return genero;
    }

    public int getDuracion() {
        return duracion;
    }
}
