package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Locale;
import java.util.ResourceBundle;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        ResourceBundle bundle = ResourceBundle.getBundle("app.MessagesBundle", new Locale("en", "US"));

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/app/main.fxml"),
            bundle
        );

        VBox root = loader.load();
        stage.setScene(new Scene(root, 520, 600));
        stage.setTitle(bundle.getString("label.title"));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
