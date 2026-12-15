package cl.tienda.magica.Model;

public abstract class ItemMagico {
    private String codigo;
    private String nombre;
    private String rareza;
    private int stock;
    private String estado;
    private String tipoItem;

    protected ItemMagico(){
    }

    public ItemMagico(String codigo, String nombre, String rareza, int stock, String estado, String tipoItem) {
        setCodigo(codigo);
        setNombre(nombre);
        setRareza(rareza);
        setStock(stock);
        setEstado(estado);
        setTipoItem(tipoItem);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("EL codigo no puede ser nulo ni estar vacio.");
        }
        this.codigo = codigo.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("EL nombre no puede ser nulo ni estar vacio.");
        }
        this.nombre = nombre;
    }

    public String getRareza() {
        return rareza;
    }

    public void setRareza(String rareza) {
        if (rareza == null || rareza.trim().isEmpty()) {
            throw new IllegalArgumentException("La rareza no puede ser nula ni estar vacía.");
        }

        String rarezaNormalizada = rareza.trim().toUpperCase();

        switch (rarezaNormalizada) {
            case "COMUN":
            case "RARO":
            case "EPICO":
            case "LEGENDARIO":
                this.rareza = rarezaNormalizada;
                break;
            default:
                throw new IllegalArgumentException("Rareza no valida. Valores permitidos: COMUN, RARO, EPICO o LEGENDARIO.");
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0){
            throw new IllegalArgumentException("El stock debe ser un numero entero mayor o igual a 0.");
        }
        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()){
            throw new IllegalArgumentException("El estado no puede ser nulo ni estar vacio.");
        }
        this.estado = estado;
    }

    public String getTipoItem() {
        return tipoItem;
    }

    public void setTipoItem(String tipoItem) {
        if (tipoItem == null || tipoItem.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de item no puede ser nulo ni estar vacio.");
        }

        String tipoNormalizado = tipoItem.trim().toUpperCase();

        switch (tipoNormalizado) {
            case "ESPADA":
            case "ARMADURA":
            case "POCION":
                this.tipoItem = tipoNormalizado;
                break;
            default:
                throw new IllegalArgumentException("Tipo no valido. Valores permitidos: ARMADURA, POCION, ESPADA.");
        }
    }

    public abstract double calcularCostoItem();

    public abstract String getItem();

    @Override
    public String toString(){return "Codigo: " + codigo + "|Tipo: " + tipoItem + "| Nombre: " + nombre;}
}