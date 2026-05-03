 import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

    public class MainUI extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label label = new Label("Payroll System - GUI Mode");
            Scene scene = new Scene(label, 400, 200);

            primaryStage.setTitle("My First JavaFX App");
            primaryStage.setScene(scene);
            primaryStage.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
}
