
public class BurradasNOException extends Exception {
    
    private String palabra;

    public BurradasNOException(String palabra) {
        super("Error no se permite lenguaje obsceno");
        this.palabra = palabra;
    }

    public String getPalabra() {
        return palabra;
    }
}