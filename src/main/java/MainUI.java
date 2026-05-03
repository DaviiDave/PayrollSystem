 import javafx.application.Application;
import javafx.scene.Scene;
 import javafx.scene.control.Button;
 import javafx.scene.control.Label;
 import javafx.scene.control.TextField;
 import javafx.scene.layout.GridPane;
 import javafx.scene.layout.VBox;
 import javafx.stage.Stage;

 import java.sql.SQLException;

 public class MainUI extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label title = new Label("Company Hire DB:)");
            title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

            TextField idInput = new TextField();
            idInput.setPromptText("Enter ID...");
            idInput.setMaxWidth(200);

            Button searchButton = new Button("Search");
            Label result = new Label("Result Here: ");
            result.setStyle("-fx-font-size: 14px;");

            //Search Logic
            searchButton.setOnAction(e -> {
                try{
                   EmployeeDAO dao = new EmployeeDAO();
                    String info = dao.searchEmployeeById(idInput.getText());
                    result.setText(info);
                }catch(SQLException exp){
                    result.setText("Database Error!");
                }
            });

            Button goToHireBtn = new Button("Hire New Employee");
            goToHireBtn.setOnAction(e -> showHireForm());


            VBox layout = new VBox(15);
            layout.setStyle("-fx-alignment: center; fx-padding: 20");
            layout.getChildren().addAll(title, idInput, searchButton, result, goToHireBtn);


            Scene scene = new Scene(layout, 400, 300);
            primaryStage.setTitle("Payroll System");
            primaryStage.setScene(scene);
            primaryStage.show();



        }

        public void showHireForm(){
            Stage hire = new Stage();
            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setStyle("-fx-padding: 20; -fx-alignment: center");

            TextField idIn = new TextField();
            TextField fnIn = new TextField();
            TextField lnIn = new TextField();
            TextField typeIn = new TextField();
            TextField deptIn = new TextField();
            TextField salIn = new TextField();
            TextField hoursIn = new TextField();
            TextField emailIn = new TextField();

            //Adding to the grid
            grid.add(new Label("ID: "), 0, 0); grid.add(idIn, 1, 0);
            grid.add(new Label("First Name: "), 0, 1); grid.add(fnIn, 1, 1);
            grid.add(new Label("Last Name: "), 0, 2); grid.add(lnIn, 1, 2);
            grid.add(new Label("Employment Type: "), 0, 3); grid.add(typeIn, 1, 3);
            grid.add(new Label("Department: "), 0, 4); grid.add(deptIn, 1, 4);
            grid.add(new Label("Base Salary: "), 0, 5); grid.add(salIn, 1, 5);
            grid.add(new Label("Working Hours: "), 0, 6); grid.add(hoursIn, 1, 6);
            grid.add(new Label("E-mail: "), 0, 7); grid.add(emailIn, 1, 7);

            Button submitBtn = new Button("Hire");
            grid.add(submitBtn, 1, 8);

            submitBtn.setOnAction(e -> {
                try {
                    EmployeeDAO dao = new EmployeeDAO();
                    // Convert numbers from String to Double/Int
                    double sal = Double.parseDouble(salIn.getText());
                    int hrs = Integer.parseInt(hoursIn.getText());

                    boolean success = dao.hireEmployee(
                            idIn.getText(), fnIn.getText(), lnIn.getText(),
                            typeIn.getText(), deptIn.getText(), sal, hrs, emailIn.getText()
                    );
                    if (success) {
                        System.out.println("Hired!");
                        hire.close(); // Close the window on success
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });

            Scene scene = new Scene(grid, 400, 450);
            hire.setTitle("Hire New Employee");
            hire.setScene(scene);
            hire.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
}
