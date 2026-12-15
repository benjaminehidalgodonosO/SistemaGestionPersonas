package cl.tienda.magica.Model;

public class Espada extends ItemMagico{
    private static final int costoBase = 100;
    private static final double extraDosManos = 0.25;

    private int danoFisico;
    private String elementoMagico;
    private boolean esDosManos;

    public Espada() {
    }

    public Espada(String codigo, String nombre, String rareza, int stock, String estado, String tipoItem,
                  int danoFisico, String elementoMagico, boolean esDosManos) {
        super(codigo, nombre, rareza, stock, estado, tipoItem);
        setDanoFisico(danoFisico);
        setElementoMagico(elementoMagico);
        this.esDosManos = esDosManos;
    }

    public int getDanoFisico() {
        return danoFisico;
    }

    public void setDanoFisico(int danofisico) {
        if (danofisico < 0){
            throw new IllegalArgumentException("El daño fisico debe ser un numero mayor a 0");
        }
        this.danoFisico = danofisico;
    }

    public String getElementoMagico() {
        if (elementoMagico == null || elementoMagico.trim().isEmpty()){
            throw new IllegalArgumentException("El Elemento magico no puede ser nulo ni estar vacio");
        }
        return elementoMagico;
    }

    public void setElementoMagico(String elementoMagico) {
        this.elementoMagico = elementoMagico;
    }

    public boolean isEsDosManos() {
        return esDosManos;
    }

    public void setEsDosManos(boolean esDosManos) {
        this.esDosManos = esDosManos;
    }

    @Override
    public double calcularCostoItem(){
        if (esDosManos == false){
            return costoBase;
        }
        return costoBase + (costoBase*extraDosManos);
    }

    public String getItem(){
        return "Espada";
    }
}