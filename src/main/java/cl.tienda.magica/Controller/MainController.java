package cl.tienda.magica.Controller;

import cl.tienda.magica.DAO.PersistenciaExeption;
import cl.tienda.magica.Model.Armadura;
import cl.tienda.magica.Model.Espada;
import cl.tienda.magica.Model.ItemMagico;
import cl.tienda.magica.Model.Pocion;
import cl.tienda.magica.Repositorio.InventarioRepositorio;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.List;

public class MainController {

    // Datos generales
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbRareza;
    @FXML private TextField txtStock;
    @FXML private TextField txtEstado;

    // Espada
    @FXML private VBox boxEspada;
    @FXML private TextField txtDanoFisico;
    @FXML private TextField txtElementoMagico;
    @FXML private CheckBox chkDosManos;

    // Armadura
    @FXML private VBox boxArmadura;
    @FXML private TextField txtDefFisica;
    @FXML private TextField txtDefMagica;
    @FXML private TextField txtMaterial;
    @FXML private TextField txtPesoKg;
    @FXML private CheckBox chkEncantable;

    // Poción
    @FXML private VBox boxPocion;
    @FXML private TextField txtTipoPocion;
    @FXML private TextField txtPuntosRestaurados;
    @FXML private TextField txtDosisMl;

    // Botones y tabla
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelarEdicion;
    @FXML private TableView<ItemMagico> tablaItems;
    @FXML private TableColumn<ItemMagico, String> colCodigo;
    @FXML private TableColumn<ItemMagico, String> colTipo;
    @FXML private TableColumn<ItemMagico, String> colNombre;
    @FXML private TableColumn<ItemMagico, String> colRareza;
    @FXML private TableColumn<ItemMagico, String> colDetalle;
    @FXML private TableColumn<ItemMagico, Number> colCosto;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;
    @FXML private Label lblEstado;

    private final InventarioRepositorio repositorio = new InventarioRepositorio();
    private final ObservableList<ItemMagico> itemsObservable = FXCollections.observableArrayList();
    private String codigoEnEdicion = null;

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("ESPADA", "ARMADURA", "POCION"));
        cmbRareza.setItems(FXCollections.observableArrayList("COMUN", "RARO", "EPICO", "LEGENDARIO"));

        configurarColumnas();
        tablaItems.setItems(itemsObservable);

        cmbTipo.valueProperty().addListener((obs, oldVal, newVal) -> actualizarSeccionesTipo(newVal));
        actualizarSeccionesTipo(null);
        setModoEdicion(false);

        cargarTabla();
    }

    private void configurarColumnas() {
        colCodigo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCodigo()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getItem()));
        colNombre.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombre()));
        colRareza.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getRareza()));
        colDetalle.setCellValueFactory(cell -> new SimpleStringProperty(obtenerDetalle(cell.getValue())));
        colCosto.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().calcularCostoItem()));
    }

    private void actualizarSeccionesTipo(String tipo) {
        boolean esEspada = "ESPADA".equalsIgnoreCase(tipo);
        boolean esArmadura = "ARMADURA".equalsIgnoreCase(tipo);
        boolean esPocion = "POCION".equalsIgnoreCase(tipo);

        boxEspada.setDisable(!esEspada);
        boxArmadura.setDisable(!esArmadura);
        boxPocion.setDisable(!esPocion);

        if (!esEspada) {
            txtDanoFisico.clear();
            txtElementoMagico.clear();
            chkDosManos.setSelected(false);
        }
        if (!esArmadura) {
            txtDefFisica.clear();
            txtDefMagica.clear();
            txtMaterial.clear();
            txtPesoKg.clear();
            chkEncantable.setSelected(false);
        }
        if (!esPocion) {
            txtTipoPocion.clear();
            txtPuntosRestaurados.clear();
            txtDosisMl.clear();
        }
    }

    @FXML
    private void onRegistrar() {
        try {
            ItemMagico item = construirItemDesdeFormulario();

            if (codigoEnEdicion == null) {
                repositorio.guardar(item);
                mostrarEstado("Ítem \"" + item.getNombre() + "\" (" + item.getCodigo() + ") registrado.", false);
            } else {
                item.setCodigo(codigoEnEdicion);
                repositorio.actualizar(item);
                mostrarEstado("Ítem \"" + item.getNombre() + "\" (" + item.getCodigo() + ") actualizado.", false);
            }

            limpiarFormulario();
            setModoEdicion(false);
            cargarTabla();
        } catch (IllegalArgumentException | PersistenciaExeption e) {
            mostrarEstado(e.getMessage(), true);
        }
    }

    @FXML
    private void onEditar() {
        ItemMagico seleccionado = tablaItems.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarEstado("Selecciona un ítem de la tabla para editar.", true);
            return;
        }

        codigoEnEdicion = seleccionado.getCodigo();
        setModoEdicion(true);

        cmbTipo.setValue(seleccionado.getTipoItem());
        txtCodigo.setText(seleccionado.getCodigo());
        txtCodigo.setDisable(true);
        txtNombre.setText(seleccionado.getNombre());
        cmbRareza.setValue(seleccionado.getRareza());
        txtStock.setText(String.valueOf(seleccionado.getStock()));
        txtEstado.setText(seleccionado.getEstado());

        if (seleccionado instanceof Espada espada) {
            txtDanoFisico.setText(String.valueOf(espada.getDanoFisico()));
            txtElementoMagico.setText(espada.getElementoMagico());
            chkDosManos.setSelected(espada.isEsDosManos());
        } else if (seleccionado instanceof Armadura armadura) {
            txtDefFisica.setText(String.valueOf(armadura.getDefFisica()));
            txtDefMagica.setText(String.valueOf(armadura.getDefMagica()));
            txtMaterial.setText(armadura.getMaterial());
            txtPesoKg.setText(String.valueOf(armadura.getPesoEnKg()));
            chkEncantable.setSelected(armadura.isEncantable());
        } else if (seleccionado instanceof Pocion pocion) {
            txtTipoPocion.setText(pocion.getTipoPocion());
            txtPuntosRestaurados.setText(String.valueOf(pocion.getPuntosRestaurados()));
            txtDosisMl.setText(String.valueOf(pocion.getDosisMl()));
        }

        mostrarEstado("Editando ítem con código " + seleccionado.getCodigo() + ".", false);
    }

    @FXML
    private void onCancelarEdicion() {
        limpiarFormulario();
        setModoEdicion(false);
        mostrarEstado("Edición cancelada.", false);
    }

    @FXML
    private void onEliminar() {
        ItemMagico seleccionado = tablaItems.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarEstado("Selecciona un ítem de la tabla para eliminar.", true);
            return;
        }

        try {
            repositorio.eliminar(seleccionado);
            if (seleccionado.getCodigo().equals(codigoEnEdicion)) {
                limpiarFormulario();
                setModoEdicion(false);
            }
            cargarTabla();
            mostrarEstado("Ítem \"" + seleccionado.getNombre() + "\" eliminado correctamente.", false);
        } catch (PersistenciaExeption e) {
            mostrarEstado(e.getMessage(), true);
        }
    }

    private ItemMagico construirItemDesdeFormulario() {
        String tipo = cmbTipo.getValue();
        String codigo = txtCodigo.getText();
        String nombre = txtNombre.getText();
        String rareza = cmbRareza.getValue();
        int stock = parsearEntero(txtStock.getText(), "el stock", 0);
        String estado = txtEstado.getText();

        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Debes seleccionar un tipo de ítem.");
        }

        return switch (tipo) {
            case "ESPADA" -> {
                int dano = parsearEntero(txtDanoFisico.getText(), "el daño físico", 0);
                String elemento = txtElementoMagico.getText();
                boolean dosManos = chkDosManos.isSelected();
                yield new Espada(codigo, nombre, rareza, stock, estado, tipo, dano, elemento, dosManos);
            }
            case "ARMADURA" -> {
                int defFis = parsearEntero(txtDefFisica.getText(), "la defensa física", 0);
                int defMag = parsearEntero(txtDefMagica.getText(), "la defensa mágica", 0);
                String material = txtMaterial.getText();
                double peso = parsearDoubleMayorQueCero(txtPesoKg.getText(), "el peso en kg");
                boolean encantable = chkEncantable.isSelected();
                yield new Armadura(codigo, nombre, rareza, stock, estado, tipo, defFis, defMag, material, peso, encantable);
            }
            case "POCION" -> {
                String tipoPocion = txtTipoPocion.getText();
                int puntos = parsearEntero(txtPuntosRestaurados.getText(), "los puntos restaurados", 0);
                int dosis = parsearEntero(txtDosisMl.getText(), "la dosis en ml", 0);
                yield new Pocion(codigo, nombre, rareza, stock, estado, tipo, tipoPocion, puntos, dosis);
            }
            default -> throw new IllegalArgumentException("Tipo de ítem no válido.");
        };
    }

    private int parsearEntero(String texto, String campo, int minimo) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Debes ingresar " + campo + ".");
        }
        try {
            int valor = Integer.parseInt(texto.trim());
            if (valor < minimo) {
                throw new IllegalArgumentException(campo + " debe ser mayor o igual a " + minimo + ".");
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(campo + " debe ser un número entero válido.");
        }
    }

    private double parsearDoubleMayorQueCero(String texto, String campo) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Debes ingresar " + campo + ".");
        }
        try {
            double valor = Double.parseDouble(texto.trim().replace(',', '.'));
            if (valor <= 0) {
                throw new IllegalArgumentException(campo + " debe ser mayor a 0.");
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(campo + " debe ser un número válido.");
        }
    }

    private void cargarTabla() {
        try {
            List<ItemMagico> lista = repositorio.listarTodo();
            itemsObservable.setAll(lista);
        } catch (PersistenciaExeption e) {
            mostrarEstado("Error al cargar inventario: " + e.getMessage(), true);
        }
    }

    private void limpiarFormulario() {
        cmbTipo.setValue(null);
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtNombre.clear();
        cmbRareza.setValue(null);
        txtStock.clear();
        txtEstado.clear();

        txtDanoFisico.clear();
        txtElementoMagico.clear();
        chkDosManos.setSelected(false);

        txtDefFisica.clear();
        txtDefMagica.clear();
        txtMaterial.clear();
        txtPesoKg.clear();
        chkEncantable.setSelected(false);

        txtTipoPocion.clear();
        txtPuntosRestaurados.clear();
        txtDosisMl.clear();

        tablaItems.getSelectionModel().clearSelection();
    }

    private void setModoEdicion(boolean editando) {
        btnRegistrar.setText(editando ? "Guardar cambios" : "Registrar");
        btnCancelarEdicion.setDisable(!editando);
        if (!editando) {
            codigoEnEdicion = null;
            txtCodigo.setDisable(false);
        }
    }

    private String obtenerDetalle(ItemMagico item) {
        if (item instanceof Espada e) {
            return "Daño " + e.getDanoFisico() + " • " + e.getElementoMagico() + (e.isEsDosManos() ? " • 2 manos" : "");
        }
        if (item instanceof Armadura a) {
            return a.getMaterial() + " • " + a.getPesoEnKg() + "kg • Def " + a.getDefFisica() + "/" + a.getDefMagica()
                    + (a.isEncantable() ? " • Encantable" : "");
        }
        if (item instanceof Pocion p) {
            return p.getTipoPocion() + " • " + p.getDosisMl() + "ml • +" + p.getPuntosRestaurados() + " pts";
        }
        return "";
    }

    private void mostrarEstado(String mensaje, boolean esError) {
        lblEstado.setText(mensaje);
        if (esError) {
            lblEstado.setStyle("-fx-background-color: #fde8e8; -fx-text-fill: #9b1c1c; -fx-padding: 8 12; -fx-border-color: #f8b4b4; -fx-border-radius: 3; -fx-background-radius: 3;");
        } else {
            lblEstado.setStyle("-fx-background-color: #eef6e9; -fx-text-fill: #1f4d2e; -fx-padding: 8 12; -fx-border-color: #b7d7a8; -fx-border-radius: 3; -fx-background-radius: 3;");
        }
    }
}