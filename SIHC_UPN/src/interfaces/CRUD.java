package interfaces;

import java.util.List;

public interface CRUD<T> {

    boolean insertar(T objeto);

    boolean actualizar(T objeto);

    boolean eliminar(int id);

    T buscar(int id);

    List<T> listar();

}