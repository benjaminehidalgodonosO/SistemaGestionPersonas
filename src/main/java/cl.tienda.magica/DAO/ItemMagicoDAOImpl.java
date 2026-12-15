package cl.tienda.magica.DAO;

import cl.tienda.magica.Conexion.ConexionBD;
import cl.tienda.magica.Model.Armadura;
import cl.tienda.magica.Model.Espada;
import cl.tienda.magica.Model.ItemMagico;
import cl.tienda.magica.Model.Pocion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemMagicoDAOImpl implements ItemMagicoDAO {

    private static final String SQL_INSERT_ITEM =
            "INSERT INTO ITEM_MAGICO (CODIGO, NOMBRE, RAREZA, PRECIO_ORO, STOCK, ESTADO, TIPO_ITEM) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_INSERT_ESPADA =
            "INSERT INTO ESPADA (ID_ITEM, DANO_FISICO, ELEMENTO_MAGICO, ES_DOS_MANOS) " +
                    "SELECT ID_ITEM, ?, ?, ? FROM ITEM_MAGICO WHERE CODIGO = ?";

    private static final String SQL_INSERT_ARMADURA =
            "INSERT INTO ARMADURA (ID_ITEM, DEFENSA_FISICA, DEFENSA_MAGICA, MATERIAL, PESO_KG) " +
                    "SELECT ID_ITEM, ?, ?, ?, ? FROM ITEM_MAGICO WHERE CODIGO = ?";

    private static final String SQL_INSERT_POCION =
            "INSERT INTO POCION (ID_ITEM, TIPO_POCION, PUNTOS_RESTAURADOS, DOSIS_ML) " +
                    "SELECT ID_ITEM, ?, ?, ? FROM ITEM_MAGICO WHERE CODIGO = ?";

    private static final String SQL_SELECT_TODO =
            "SELECT i.CODIGO, i.NOMBRE, i.RAREZA, i.PRECIO_ORO, i.STOCK, i.ESTADO, i.TIPO_ITEM, " +
                    "       e.DANO_FISICO, e.ELEMENTO_MAGICO, e.ES_DOS_MANOS, " +
                    "       a.DEFENSA_FISICA, a.DEFENSA_MAGICA, a.MATERIAL, a.PESO_KG, " +
                    "       p.TIPO_POCION, p.PUNTOS_RESTAURADOS, p.DOSIS_ML " +
                    "FROM ITEM_MAGICO i " +
                    "LEFT JOIN ESPADA e   ON i.ID_ITEM = e.ID_ITEM " +
                    "LEFT JOIN ARMADURA a ON i.ID_ITEM = a.ID_ITEM " +
                    "LEFT JOIN POCION p   ON i.ID_ITEM = p.ID_ITEM " +
                    "ORDER BY i.CODIGO ASC";

    private static final String SQL_UPDATE_ITEM =
            "UPDATE ITEM_MAGICO SET NOMBRE = ?, RAREZA = ?, PRECIO_ORO = ?, STOCK = ?, ESTADO = ? " +
                    "WHERE CODIGO = ?";

    private static final String SQL_UPDATE_ESPADA =
            "UPDATE ESPADA SET DANO_FISICO = ?, ELEMENTO_MAGICO = ?, ES_DOS_MANOS = ? " +
                    "WHERE ID_ITEM = (SELECT ID_ITEM FROM ITEM_MAGICO WHERE CODIGO = ?)";

    private static final String SQL_UPDATE_ARMADURA =
            "UPDATE ARMADURA SET DEFENSA_FISICA = ?, DEFENSA_MAGICA = ?, MATERIAL = ?, PESO_KG = ? " +
                    "WHERE ID_ITEM = (SELECT ID_ITEM FROM ITEM_MAGICO WHERE CODIGO = ?)";

    private static final String SQL_UPDATE_POCION =
            "UPDATE POCION SET TIPO_POCION = ?, PUNTOS_RESTAURADOS = ?, DOSIS_ML = ? " +
                    "WHERE ID_ITEM = (SELECT ID_ITEM FROM ITEM_MAGICO WHERE CODIGO = ?)";

    private static final String SQL_DELETE_ESPADA =
            "DELETE FROM ESPADA WHERE ID_ITEM = (SELECT ID_ITEM FROM ITEM_MAGICO WHERE CODIGO = ?)";

    private static final String SQL_DELETE_ARMADURA =
            "DELETE FROM ARMADURA WHERE ID_ITEM = (SELECT ID_ITEM FROM ITEM_MAGICO WHERE CODIGO = ?)";

    private static final String SQL_DELETE_POCION =
            "DELETE FROM POCION WHERE ID_ITEM = (SELECT ID_ITEM FROM ITEM_MAGICO WHERE CODIGO = ?)";

    private static final String SQL_DELETE_ITEM =
            "DELETE FROM ITEM_MAGICO WHERE CODIGO = ?";

    @Override
    public List<ItemMagico> listarTodo() throws PersistenciaExeption {
        List<ItemMagico> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_TODO);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearFila(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al listar ítems mágicos desde Oracle: " + e.getMessage(), e);
        }
    }

    @Override
    public void insertar(ItemMagico itemMagico) throws PersistenciaExeption {
        if (itemMagico == null) {
            throw new PersistenciaExeption("El ítem mágico no puede ser nulo.");
        }

        String tipo = resolverTipo(itemMagico);

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT_ITEM)) {
                    ps.setString(1, itemMagico.getCodigo());
                    ps.setString(2, itemMagico.getNombre());
                    ps.setString(3, itemMagico.getRareza());
                    ps.setDouble(4, itemMagico.calcularCostoItem());
                    ps.setInt(5, itemMagico.getStock());
                    ps.setString(6, itemMagico.getEstado());
                    ps.setString(7, tipo);
                    ps.executeUpdate();
                }

                insertarSubtipo(conn, itemMagico);
                conn.commit();
            } catch (Exception ex) {
                conn.rollback();
                if (ex instanceof PersistenciaExeption pe) {
                    throw pe;
                }
                throw new PersistenciaExeption("Error al insertar el ítem mágico en Oracle: " + ex.getMessage(), ex);
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error de conexión al insertar ítem mágico: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(ItemMagico itemMagico) throws PersistenciaExeption {
        if (itemMagico == null) {
            throw new PersistenciaExeption("El ítem mágico no puede ser nulo.");
        }

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE_ITEM)) {
                    ps.setString(1, itemMagico.getNombre());
                    ps.setString(2, itemMagico.getRareza());
                    ps.setDouble(3, itemMagico.calcularCostoItem());
                    ps.setInt(4, itemMagico.getStock());
                    ps.setString(5, itemMagico.getEstado());
                    ps.setString(6, itemMagico.getCodigo());
                    int filas = ps.executeUpdate();
                    if (filas == 0) {
                        throw new PersistenciaExeption("No se encontró el ítem con código " + itemMagico.getCodigo() + " para actualizar.");
                    }
                }

                actualizarSubtipo(conn, itemMagico);
                conn.commit();
            } catch (Exception ex) {
                conn.rollback();
                if (ex instanceof PersistenciaExeption pe) {
                    throw pe;
                }
                throw new PersistenciaExeption("Error al actualizar el ítem mágico en Oracle: " + ex.getMessage(), ex);
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error de conexión al actualizar ítem mágico: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(ItemMagico itemMagico) throws PersistenciaExeption {
        if (itemMagico == null || itemMagico.getCodigo() == null || itemMagico.getCodigo().isBlank()) {
            throw new PersistenciaExeption("Debe indicar un ítem válido con código para eliminar.");
        }

        String codigo = itemMagico.getCodigo().trim();

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement p1 = conn.prepareStatement(SQL_DELETE_ESPADA);
                     PreparedStatement p2 = conn.prepareStatement(SQL_DELETE_ARMADURA);
                     PreparedStatement p3 = conn.prepareStatement(SQL_DELETE_POCION)) {
                    p1.setString(1, codigo);
                    p1.executeUpdate();
                    p2.setString(1, codigo);
                    p2.executeUpdate();
                    p3.setString(1, codigo);
                    p3.executeUpdate();
                }

                try (PreparedStatement pItem = conn.prepareStatement(SQL_DELETE_ITEM)) {
                    pItem.setString(1, codigo);
                    int filas = pItem.executeUpdate();
                    if (filas == 0) {
                        throw new PersistenciaExeption("No se encontró el ítem con código " + codigo + " para eliminar.");
                    }
                }

                conn.commit();
            } catch (Exception ex) {
                conn.rollback();
                if (ex instanceof PersistenciaExeption pe) {
                    throw pe;
                }
                throw new PersistenciaExeption("Error al eliminar el ítem mágico en Oracle: " + ex.getMessage(), ex);
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error de conexión al eliminar ítem mágico: " + e.getMessage(), e);
        }
    }

    private void insertarSubtipo(Connection conn, ItemMagico item) throws SQLException, PersistenciaExeption {
        if (item instanceof Espada espada) {
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT_ESPADA)) {
                ps.setInt(1, espada.getDanoFisico());
                ps.setString(2, espada.getElementoMagico());
                ps.setInt(3, espada.isEsDosManos() ? 1 : 0);
                ps.setString(4, espada.getCodigo());
                ps.executeUpdate();
            }
        } else if (item instanceof Armadura armadura) {
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT_ARMADURA)) {
                ps.setInt(1, armadura.getDefFisica());
                ps.setInt(2, armadura.getDefMagica());
                ps.setString(3, armadura.getMaterial());
                ps.setDouble(4, armadura.getPesoEnKg());
                ps.setString(5, armadura.getCodigo());
                ps.executeUpdate();
            }
        } else if (item instanceof Pocion pocion) {
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT_POCION)) {
                ps.setString(1, pocion.getTipoPocion());
                ps.setInt(2, pocion.getPuntosRestaurados());
                ps.setInt(3, pocion.getDosisMl());
                ps.setString(4, pocion.getCodigo());
                ps.executeUpdate();
            }
        } else {
            throw new PersistenciaExeption("Subtipo de ítem mágico no soportado.");
        }
    }

    private void actualizarSubtipo(Connection conn, ItemMagico item) throws SQLException, PersistenciaExeption {
        if (item instanceof Espada espada) {
            try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE_ESPADA)) {
                ps.setInt(1, espada.getDanoFisico());
                ps.setString(2, espada.getElementoMagico());
                ps.setInt(3, espada.isEsDosManos() ? 1 : 0);
                ps.setString(4, espada.getCodigo());
                ps.executeUpdate();
            }
        } else if (item instanceof Armadura armadura) {
            try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE_ARMADURA)) {
                ps.setInt(1, armadura.getDefFisica());
                ps.setInt(2, armadura.getDefMagica());
                ps.setString(3, armadura.getMaterial());
                ps.setDouble(4, armadura.getPesoEnKg());
                ps.setString(5, armadura.getCodigo());
                ps.executeUpdate();
            }
        } else if (item instanceof Pocion pocion) {
            try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE_POCION)) {
                ps.setString(1, pocion.getTipoPocion());
                ps.setInt(2, pocion.getPuntosRestaurados());
                ps.setInt(3, pocion.getDosisMl());
                ps.setString(4, pocion.getCodigo());
                ps.executeUpdate();
            }
        } else {
            throw new PersistenciaExeption("Subtipo de ítem mágico no soportado.");
        }
    }

    private ItemMagico mapearFila(ResultSet rs) throws SQLException, PersistenciaExeption {
        String codigo = rs.getString("CODIGO");
        String nombre = rs.getString("NOMBRE");
        String rareza = rs.getString("RAREZA");
        int stock = rs.getInt("STOCK");
        String estado = rs.getString("ESTADO");
        String tipo = rs.getString("TIPO_ITEM");

        return switch (tipo == null ? "" : tipo.trim().toUpperCase()) {
            case "ESPADA" -> new Espada(
                    codigo,
                    nombre,
                    rareza,
                    stock,
                    estado,
                    "ESPADA",
                    rs.getInt("DANO_FISICO"),
                    rs.getString("ELEMENTO_MAGICO"),
                    rs.getInt("ES_DOS_MANOS") == 1
            );
            case "ARMADURA" -> new Armadura(
                    codigo,
                    nombre,
                    rareza,
                    stock,
                    estado,
                    "ARMADURA",
                    rs.getInt("DEFENSA_FISICA"),
                    rs.getInt("DEFENSA_MAGICA"),
                    rs.getString("MATERIAL"),
                    rs.getDouble("PESO_KG"),
                    false
            );
            case "POCION", "POCIÓN" -> new Pocion(
                    codigo,
                    nombre,
                    rareza,
                    stock,
                    estado,
                    "POCION",
                    rs.getString("TIPO_POCION"),
                    rs.getInt("PUNTOS_RESTAURADOS"),
                    rs.getInt("DOSIS_ML")
            );
            default -> throw new PersistenciaExeption("Tipo de ítem desconocido en base de datos: " + tipo);
        };
    }

    private String resolverTipo(ItemMagico item) throws PersistenciaExeption {
        if (item instanceof Espada) return "ESPADA";
        if (item instanceof Armadura) return "ARMADURA";
        if (item instanceof Pocion) return "POCION";
        throw new PersistenciaExeption("Tipo de ítem inválido.");
    }
}