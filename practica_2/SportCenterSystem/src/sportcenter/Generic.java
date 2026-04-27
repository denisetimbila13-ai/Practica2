package sportcenter;
import java.util.ArrayList;

public class Generic <T> {

    private ArrayList<T> lista;

    public Generic() {
        lista = new ArrayList<>();
    }

    public void agregar(T elemento) {
        lista.add(elemento);
    }

    public ArrayList<T> getLista() {
        return lista;
    }

    public int total() {
        return lista.size();
    }
}