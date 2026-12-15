package cl.tienda.magica;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        URL fxmlUrl = App.class.getResource("/TiendaMagica/main-view.fxml");
        if (fxmlUrl == null) {
            throw new IOException("No se encontró el archivo /TiendaMagica/main-view.fxml en resources.");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
        Scene scene = new Scene(fxmlLoader.load(), 1060, 680);
        stage.setTitle("Tienda Mágica - Gestión de Inventario");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}