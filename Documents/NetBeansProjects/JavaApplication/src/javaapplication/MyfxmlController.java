package javaapplication;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;

public class MyfxmlController implements Initializable {

    @FXML private TextField nameIn;
    @FXML private TextField addressIn;
    @FXML private TextField phoneIn;
    @FXML private ToggleGroup tg;
    @FXML private DatePicker datePick;
    @FXML private ImageView imgView;
    @FXML private ListView<String> list1;
    @FXML private ListView<String> list2;
    @FXML private TextArea txtArea;
    @FXML private Slider sizeSlide;
    @FXML private ColorPicker colorPick;
    @FXML private AnchorPane rootPane;
    @FXML private BorderPane rootBorder;

    private File selectedImageFile;

    private String currentFamily = "Arial";
    private String currentSize = "13px";
    private String currentStyle = "normal";
    private String currentWeight = "normal";

    // ================= IMAGE =================
    @FXML
    private void btnPhoto() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
        );
        File file = fc.showOpenDialog(null);
        if (file != null) {
            selectedImageFile = file;
            imgView.setImage(new Image(file.toURI().toString()));
        }
    }

    // ================= SKILLS =================
    @FXML
    private void toRight() {
        String s = list1.getSelectionModel().getSelectedItem();
        if (s != null) {
            list2.getItems().add(s);
            list1.getItems().remove(s);
        }
    }

    @FXML
    private void toLeft() {
        String s = list2.getSelectionModel().getSelectedItem();
        if (s != null) {
            list1.getItems().add(s);
            list2.getItems().remove(s);
        }
    }

    // ================= COVER LETTER =================
    @FXML
    private void btnLetter() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fc.showOpenDialog(null);

        if (file != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                StringBuilder text = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    text.append(line).append("\n");
                }
                txtArea.setText(text.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // ================= SAVE =================
    @FXML
    private void saveBtn() {
        if (!validate()) return;

        try {
            String fileName = nameIn.getText().trim().replaceAll("\\s+", "_") + "_" + (int)(Math.random() * 10000) + ".txt";
            FileWriter fw = new FileWriter(fileName);

            fw.write("Name: " + nameIn.getText() + "\n");
            fw.write("Address: " + addressIn.getText() + "\n");
            fw.write("Phone: " + phoneIn.getText() + "\n");

            RadioButton selected = (RadioButton) tg.getSelectedToggle();
            fw.write("Marital Status: " + (selected != null ? selected.getText() : "") + "\n");
            fw.write("Birthdate: " + datePick.getValue() + "\n");
            fw.write("Skills: " + list2.getItems() + "\n");
            fw.write("Cover Letter:\n" + txtArea.getText() + "\n");
            fw.write("Image: " + (selectedImageFile != null ? selectedImageFile.getName() : ""));
            fw.close();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Application saved successfully to file: " + fileName);
            alert.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VALIDATION =================
    private boolean validate() {
        if (nameIn.getText().isEmpty()) return error("Name is required");
        if (addressIn.getText().isEmpty()) return error("Address is required");
        if (phoneIn.getText().isEmpty() || !phoneIn.getText().matches("\\d+"))
            return error("Valid phone containing numbers only is required");
        if (tg.getSelectedToggle() == null) return error("Select marital status");
        if (datePick.getValue() == null) return error("Select birthdate");
        if (datePick.getValue().isAfter(LocalDate.of(2010, 1, 1)))
            return error("Birthdate must be before or equal to 1/1/2010");
        if (list2.getItems().isEmpty()) return error("Select at least one skill");
        if (txtArea.getText().isEmpty()) return error("Cover letter content required");
        if (selectedImageFile == null) return error("Upload personal image required");

        return true;
    }

    private boolean error(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR); // استخدام الرمز التحذيري الأحمر المناسب للأخطاء
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
        return false;
    }

    // ================= MENU ACTIONS =================
    @FXML
    private void handleExit() {
        System.exit(0);
    }

    @FXML
    private void handleAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About System");
        alert.setHeaderText("Job Application System");
        alert.setContentText("Purpose: Facilitates and organizes submission of job requests.\n" +
                             "Developer: Raghad Haniya\n" +
                             "ID: 220221528");
        alert.showAndWait();
    }

    // --- Appearance Event Handlers ---
    @FXML private void changeFontArial() { currentFamily = "Arial"; updateRootStyle(); }
    @FXML private void changeFontTimes() { currentFamily = "Times New Roman"; updateRootStyle(); }
    @FXML private void changeFontCourier() { currentFamily = "Courier New"; updateRootStyle(); }

    @FXML private void changeSizeSmall() { currentSize = "12px"; updateRootStyle(); }
    @FXML private void changeSizeMedium() { currentSize = "16px"; updateRootStyle(); }
    @FXML private void changeSizeLarge() { currentSize = "20px"; updateRootStyle(); }

    @FXML private void changeStyleNormal() { currentStyle = "normal"; currentWeight = "normal"; updateRootStyle(); }
    @FXML private void changeStyleBold() { currentStyle = "normal"; currentWeight = "bold"; updateRootStyle(); }
    @FXML private void changeStyleItalic() { currentStyle = "italic"; currentWeight = "normal"; updateRootStyle(); }

    private void updateRootStyle() {
        String baseStyle = "-fx-font-family: '" + currentFamily + "'; " +
                          "-fx-font-size: " + currentSize + "; " +
                          "-fx-font-style: " + currentStyle + "; " +
                          "-fx-font-weight: " + currentWeight + ";";
        
        // الحفاظ على لون الخلفية الحالي عند تحديث الخطوط
        String color = "#" + colorPick.getValue().toString().substring(2, 8);
        rootPane.setStyle(baseStyle + " -fx-background-color: " + color + ";");
    }

    // ================= INIT =================
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // تعبئة المهارات الأولية المتاحة
        list1.getItems().addAll("Java", "HTML", "CSS", "JavaScript", "Python", "C++", "PHP");

        // التحكم الفوري بحجم خط الـ TextArea عبر الـ Slider
        sizeSlide.valueProperty().addListener((obs, oldV, newV) -> {
            txtArea.setStyle("-fx-font-size: " + newV.intValue() + "px;");
        });

        // تغيير لون الخلفية ً
        colorPick.setValue(javafx.scene.paint.Color.web("#f4f6f8"));
        colorPick.setOnAction(e -> {
            updateRootStyle();
        });

        // تعطيل اختيار التواريخ بعد 1-1-2010 برمجياً
        datePick.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date != null && date.isAfter(LocalDate.of(2010, 1, 1))) {
                    setDisable(true);
                    setStyle("-fx-background-color: #ffcccc;"); // تلوين الأيام المعطلة بالأحمر
                }
            }
        });
    }
}