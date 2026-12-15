package cl.tienda.magica.DAO;

import cl.tienda.magica.Model.ItemMagico;
import java.util.List;

public interface ItemMagicoDAO {
    List<ItemMagico> listarTodo() throws PersistenciaExeption;
    void insertar(ItemMagico itemMagico) throws PersistenciaExeption;
    void actualizar(ItemMagico itemMagico) throws PersistenciaExeption;
    void eliminar(ItemMagico itemMagico) throws PersistenciaExeption;
}