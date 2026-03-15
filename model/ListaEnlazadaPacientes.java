package model;

import java.util.ArrayList;
import java.util.List;

public class ListaEnlazadaPacientes {
    private Nodo cabeza;

    private class Nodo {
        Paciente paciente;
        Nodo siguiente;

        Nodo(Paciente p) {
            this.paciente = p;
        }
    }

    // 1. Agregar nuevo paciente (Insertar al inicio O(1))
    public void agregar(Paciente p) {
        Nodo nuevo = new Nodo(p);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    // 2. Buscar por ID único (O(n))
    public Paciente buscar(int id) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.paciente.getId() == id)
                return actual.paciente;
            actual = actual.siguiente;
        }
        return null;
    }

    // 3. Eliminar paciente (O(n))
    public boolean eliminar(int id) {
        if (cabeza == null)
            return false;
        if (cabeza.paciente.getId() == id) {
            cabeza = cabeza.siguiente;
            return true;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.paciente.getId() == id) {
                actual.siguiente = actual.siguiente.siguiente;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    // 4. Obtener todos los pacientes para la JTable
    public List<Paciente> obtenerLista() {
        List<Paciente> lista = new ArrayList<>();
        Nodo actual = cabeza;
        while (actual != null) {
            lista.add(actual.paciente);
            actual = actual.siguiente;
        }
        return lista;
    }
}
