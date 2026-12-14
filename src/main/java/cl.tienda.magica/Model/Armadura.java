package cl.tienda.magica.Model;

public class Armadura extends ItemMagico implements Encantable{
    private static final int costoBase = 80;
    private static final double extraPorEncanto = 0.5;

    private int defFisica;
    private int defMagica;
    private String material;
    private double pesoEnKg;
    private boolean encantable;

    public Armadura(){
    }

    public Armadura(String codigo, String nombre, String rareza, int stock, String estado, String tipo, int defFisica, int defMagica, String material, double pesoEnKg, boolean encantable) {
        super(codigo, nombre, rareza, stock, estado, tipo);
        setDefFisica(defFisica);
        setDefMagica(defMagica);
        setMaterial(material);
        setPesoEnKg(pesoEnKg);
        this.encantable = false;
    }

    public int getDefFisica() {
        return defFisica;
    }

    public void setDefFisica(int defFisica) {
        if( defFisica < 0){
            throw new IllegalArgumentException("La defensa fisica debe ser un numero entero mayor o igual 0");
        }
        this.defFisica = defFisica;
    }

    public int getDefMagica() {
        return defMagica;
    }

    public void setDefMagica(int defMagica) {
        if( defMagica < 0){
            throw new IllegalArgumentException("La defensa magica debe ser un numero entero mayor o igual 0");
        }
        this.defMagica = defMagica;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if(material == null || material.trim().isEmpty()){
            throw new IllegalArgumentException("El material no puede ser nulo ni estar vacio");
        }
        this.material = material;
    }

    public double getPesoEnKg() {
        return pesoEnKg;
    }

    public void setPesoEnKg(double pesoEnKg) {
        if (pesoEnKg <= 0){
            throw new IllegalArgumentException("El peso debe ser un numero mayor a 0");
        }
        this.pesoEnKg = pesoEnKg;
    }

    public boolean isEncantable() {
        return encantable;
    }

    public void setEncantable(boolean encantable) {
        this.encantable = encantable;
    }

    @Override
    public boolean sePuedeEncantar() {
        return this.encantable;
    }

    @Override
    public void marcarPosibilidadEncanto() {
        this.encantable = true;
    }

    @Override
    public double calcularCostoItem(){
        if (encantable == false){
            return costoBase;
        }
        return costoBase + (costoBase*extraPorEncanto);
    }

    @Override
    public String getItem() {
        return "Armadura";
    }
}