import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GuiHelloWorld extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button btn = new Button("Greet");
        btn.setOnAction(e -> {
            System.out.println("JavaFX Hello World!");
        });
        StackPane root = new StackPane(btn);
        Scene scene = new Scene(root, 300, 250);
        primaryStage.setTitle("JavaFX Hello World!");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
