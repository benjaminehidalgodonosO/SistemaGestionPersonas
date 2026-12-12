package cl.tienda.magica.DAO;

public class PersistenciaExeption extends Exception {

    public PersistenciaExeption(String mensaje) {
        super(mensaje);
    }

    public PersistenciaExeption(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}