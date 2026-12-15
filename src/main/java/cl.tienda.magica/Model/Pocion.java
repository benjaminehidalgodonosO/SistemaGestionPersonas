package cl.tienda.magica.Model;

public class Pocion extends ItemMagico {
    private static final int costoBase = 100;
    private static final double extraCienMl = 0.3;

    public String tipoPocion;
    public int puntosRestaurados;
    public int dosisMl;

    public Pocion() {
    }

    public Pocion(String codigo, String nombre, String rareza, int stock, String estado, String tipoItem, String tipoPocion, int puntosRestaurados, int dosisMl) {
        super(codigo, nombre, rareza, stock, estado, tipoItem);
        setTipo(tipoPocion);
        setPuntosRestaurados(puntosRestaurados);
        setDosisMl(dosisMl);
    }

    public String getTipoPocion() {
        return tipoPocion;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()){
            throw new IllegalArgumentException("El Tipo de pocion no puede ser nulo ni estar vacio");
        }
        this.tipoPocion = tipoPocion;
    }

    public int getPuntosRestaurados() {

        return puntosRestaurados;
    }

    public void setPuntosRestaurados(int puntosRestaurados) {
        if (puntosRestaurados < 0){
            throw new IllegalArgumentException("La cantidad de puntos restaurados debe ser un numero mayor a 0");
        }
        this.puntosRestaurados = puntosRestaurados;
    }

    public int getDosisMl() {
        return dosisMl;
    }

    public void setDosisMl(int dosisMl) {
        if (dosisMl < 0){
            throw new IllegalArgumentException("La dosis debe ser un numero mayor a 0");
        }
        this.dosisMl = dosisMl;
    }

    @Override
    public double calcularCostoItem(){
        if (dosisMl < 100){
            return  costoBase;
        }
        return costoBase + (costoBase*extraCienMl);
    }

    @Override
    public String getItem(){
        return "Pocion";
    }
}
