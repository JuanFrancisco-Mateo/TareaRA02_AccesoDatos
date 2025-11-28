package es.cifpcarlos3.dao;

import es.cifpcarlos3.model.Profesor;
import java.util.List;

public interface ProfesorDAO {
    Profesor obtenerPorDni(String dni);
    void insertar(Profesor p);
    void eliminar(String dni);
    List<Profesor> listarTodos();
}
