import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label labelNombre = new Label("Priscila Patricia Martin ortega");
        labelNombre.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label labelEstado = new Label("Mi primera aplicación con JavaFX");

        Button boton = new Button("¡Presióname!");
        boton.setOnAction(e -> labelEstado.setText("¡JavaFX funciona correctamente!"));

        VBox root = new VBox(15, labelNombre, labelEstado, boton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        stage.setTitle("Tu Nombre Aquí — Primera App JavaFX");
        stage.setScene(new Scene(root, 450, 200));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}