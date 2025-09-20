import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PeliculaTest {
    
    @Test
    public void testConstructorYPersistenciaDatos() {
        Pelicula pelicula = new Pelicula("El Padrino", "Francis Ford Coppola", 1972, "Drama", 175);
        
        assertEquals("El Padrino", pelicula.getTitulo());
        assertEquals("Francis Ford Coppola", pelicula.getDirector());
        assertEquals(1972, pelicula.getAñoEstreno());
        assertEquals("Drama", pelicula.getGenero());
        assertEquals(175, pelicula.getDuracion());
    }
    
    @Test
    public void testGetInformacion() {
        Pelicula pelicula = new Pelicula("Pulp Fiction", "Quentin Tarantino", 1994, "Crimen", 154);
        
        String infoEsperada = "Título: Pulp Fiction, Director: Quentin Tarantino, Año: 1994, Género: Crimen, Duración: 154 min";
        assertEquals(infoEsperada, pelicula.getInformacion());
    }
    
    @Test
    public void testEsClasica() {
        Pelicula peliculaClasica = new Pelicula("Casablanca", "Michael Curtiz", 1942, "Romance", 102);
        Pelicula peliculaNoClasica = new Pelicula("Inception", "Christopher Nolan", 2010, "Ciencia Ficción", 148);
        
        assertTrue(peliculaClasica.esClasica(), "Casablanca debería ser clásica");
        assertFalse(peliculaNoClasica.esClasica(), "Inception no debería ser clásica");
    }
    
    @Test
    public void testToStringContieneDatos() {
        Pelicula pelicula = new Pelicula("Matrix", "Hermanas Wachowski", 1999, "Ciencia Ficción", 136);
        
        String toString = pelicula.toString();
        assertTrue(toString.contains("Matrix"));
        assertTrue(toString.contains("1999"));
        assertTrue(toString.contains("Ciencia Ficción"));
    }
}
