package cl.tienda.magica.Repositorio;

import cl.tienda.magica.DAO.ItemMagicoDAO;
import cl.tienda.magica.DAO.ItemMagicoDAOImpl;
import cl.tienda.magica.DAO.PersistenciaExeption;
import cl.tienda.magica.Model.ItemMagico;

import java.util.ArrayList;
import java.util.List;

public class InventarioRepositorio {

    private final ItemMagicoDAO itemMagicoDAO;

    public InventarioRepositorio() {
        this.itemMagicoDAO = new ItemMagicoDAOImpl();
    }

    public InventarioRepositorio(ItemMagicoDAO itemMagicoDAO) {
        this.itemMagicoDAO = itemMagicoDAO;
    }

    public void guardar(ItemMagico item) throws PersistenciaExeption {
        validarItem(item);
        itemMagicoDAO.insertar(item);
    }

    public void actualizar(ItemMagico item) throws PersistenciaExeption {
        validarItem(item);
        itemMagicoDAO.actualizar(item);
    }

    public void eliminar(ItemMagico item) throws PersistenciaExeption {
        if (item == null || item.getCodigo() == null || item.getCodigo().isBlank()) {
            throw new PersistenciaExeption("Debes seleccionar un ítem válido para eliminar.");
        }
        itemMagicoDAO.eliminar(item);
    }

    public List<ItemMagico> listarTodo() throws PersistenciaExeption {
        return itemMagicoDAO.listarTodo();
    }

    public List<ItemMagico> buscarPorNombre(String texto) throws PersistenciaExeption {
        List<ItemMagico> todos = listarTodo();
        if (texto == null || texto.isBlank()) {
            return todos;
        }
        String filtro = texto.trim().toLowerCase();
        List<ItemMagico> filtrados = new ArrayList<>();
        for (ItemMagico item : todos) {
            if (item.getNombre() != null && item.getNombre().toLowerCase().contains(filtro)) {
                filtrados.add(item);
            }
        }
        return filtrados;
    }

    private void validarItem(ItemMagico item) throws PersistenciaExeption {
        if (item == null) {
            throw new PersistenciaExeption("El ítem mágico no puede ser nulo.");
        }
        if (item.getCodigo() == null || item.getCodigo().isBlank()) {
            throw new PersistenciaExeption("El código del ítem es obligatorio.");
        }
        if (item.getNombre() == null || item.getNombre().isBlank()) {
            throw new PersistenciaExeption("El nombre del ítem es obligatorio.");
        }
    }
}