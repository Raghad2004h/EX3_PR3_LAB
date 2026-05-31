
package excercise1;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 *
 * @author ragahd haniya
 */

public class Excercise1 extends Application {

    // Encapsulation
    private TextField tfNum1 = new TextField();
    private TextField tfNum2 = new TextField();
    
    private Label lblResult = new Label("Result: ");
    private Label lblHistory = new Label("");
    
    private List<String> historyList = new ArrayList<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        
        // GridPane
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(15);
        inputGrid.setAlignment(Pos.CENTER);
        
        Label lblNum1 = new Label("Number 1:");
        Label lblNum2 = new Label("Number 2:");
        
        tfNum1.setPrefWidth(200);
        tfNum2.setPrefWidth(200);
        
        inputGrid.add(lblNum1, 0, 0);
        inputGrid.add(tfNum1, 1, 0);
        inputGrid.add(lblNum2, 0, 1);
        inputGrid.add(tfNum2, 1, 1);
        
        Button btnAdd = createOpBtn("+");
        Button btnSub = createOpBtn("-");
        Button btnMul = createOpBtn("*");
        Button btnDiv = createOpBtn("/");
        
        HBox opsBox = new HBox(10, btnAdd, btnSub, btnMul, btnDiv);
        opsBox.setAlignment(Pos.CENTER);
        
        Button btnClear = new Button("Clear");
        Button btnHistory = new Button("History");
        btnClear.setPrefSize(120, 35);
        btnHistory.setPrefSize(120, 35);
        
        HBox controlBox = new HBox(15, btnClear, btnHistory);
        controlBox.setAlignment(Pos.CENTER);
        
        lblResult.setFont(Font.font("Arial", 14));
        lblHistory.setFont(Font.font("Arial", 13));
        lblHistory.setAlignment(Pos.CENTER);
        
        btnAdd.setOnAction(e -> handleCalculation("+"));
        btnSub.setOnAction(e -> handleCalculation("-"));
        btnMul.setOnAction(e -> handleCalculation("*"));
        btnDiv.setOnAction(e -> handleCalculation("/"));
        
        btnHistory.setOnAction(e -> {
            if (historyList.isEmpty()) {
                lblHistory.setText("History:\n(No history yet)");
            } else {
                StringBuilder sb = new StringBuilder("History:\n");
                for (String record : historyList) {
                    sb.append(record).append("\n");
                }
                lblHistory.setText(sb.toString());
            }
        });
        
        btnClear.setOnAction(e -> {
            tfNum1.clear();
            tfNum2.clear();
            lblResult.setText("Result: ");
            lblHistory.setText(""); 
        });
        
        VBox root = new VBox(20, inputGrid, opsBox, lblResult, controlBox, lblHistory);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.TOP_CENTER);
        
        Scene scene = new Scene(root, 420, 520);
        stage.setTitle("JavaFX Calculator With History");
        stage.setScene(scene);
        stage.show();
    }
    
    private Button createOpBtn(String op) {
        Button b = new Button(op);
        b.setPrefSize(70, 35);
        b.setFont(Font.font("Arial", 16));
        return b;
    }
    
    private void handleCalculation(String op) {
        String input1 = tfNum1.getText().trim();
        String input2 = tfNum2.getText().trim();
        
        if (!isNumeric(input1) || !isNumeric(input2)) {
            lblResult.setText("Result: Error! Invalid inputs.");
            return;
        }
        
        double num1 = Double.parseDouble(input1);
        double num2 = Double.parseDouble(input2);
        double result = 0;
        
        if (op.equals("/") && num2 == 0) {
            lblResult.setText("Result: Cannot divide by zero");
            return;
        }
        
        switch (op) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/": result = num1 / num2; break;
        }
        
        lblResult.setText("Result: " + result);
        
        String record = num1 + " " + op + " " + num2 + " = " + result;
        historyList.add(record);
    }
    
    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) return false;
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}