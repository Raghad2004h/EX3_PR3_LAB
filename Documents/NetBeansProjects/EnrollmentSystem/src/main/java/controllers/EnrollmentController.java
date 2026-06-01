package controllers;

import dao.EnrollmentDAO;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import javafx.scene.control.cell.PropertyValueFactory;

import models.Enrollment;

/**
 * FXML Controller class
 *
 * @author raghad haniya 220221528
 */

public class EnrollmentController implements Initializable {

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField courseIdField;

    @FXML
    private DatePicker enrollmentDate;

    @FXML
    private TableView<Enrollment> table;

    @FXML
    private TableColumn<Enrollment,Integer> enrollmentIdTC;

    @FXML
    private TableColumn<Enrollment,Integer> studentIdTC;

    @FXML
    private TableColumn<Enrollment,Integer> courseIdTC;

    @FXML
    private TableColumn<Enrollment,String> enrollmentDateTC;

    
    
    EnrollmentDAO enrollmentdao =
            new EnrollmentDAO();

    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        
        // ربط الاعمدة بال getters داخل model
        enrollmentIdTC.setCellValueFactory(
                new PropertyValueFactory<>("enrollmentId"));

        studentIdTC.setCellValueFactory(
                new PropertyValueFactory<>("studentId"));

        courseIdTC.setCellValueFactory(
                new PropertyValueFactory<>("courseId"));

        enrollmentDateTC.setCellValueFactory(
                new PropertyValueFactory<>("enrollmentDate"));

        
        
        // لما اكبس على صف بالتابل يعرض البيانات بالحقول
        table.getSelectionModel()
                .selectedItemProperty()
                .addListener(

                (observable, oldValue, newValue) -> {

                    if(newValue == null)
                        return;

                    studentIdField.setText(
                            String.valueOf(
                                    newValue.getStudentId()));

                    courseIdField.setText(
                            String.valueOf(
                                    newValue.getCourseId()));

                    enrollmentDate.setValue(
                            LocalDate.parse(
                                    newValue.getEnrollmentDate()));
                }
        );

        
        
        viewHandle(null);

    }

    
    
    @FXML
    private void viewHandle(ActionEvent event) {

        
        // جلب كل البيانات من الداتابيس
        List<Enrollment> enrollments =
                enrollmentdao.findAll();

        
        // عرض البيانات داخل الجدول
        if (enrollments != null) {
        table.setItems(javafx.collections.FXCollections.observableArrayList(enrollments));
    }
    }

    
    
    @FXML
    private void addHandle(ActionEvent event) {

        if(validateInputs()) {

            Integer student_id =
                    Integer.valueOf(
                            studentIdField.getText());

            Integer course_id =
                    Integer.valueOf(
                            courseIdField.getText());

            String date =
                    enrollmentDate.getValue().toString();

            
            // object جديد
            Enrollment e =
                    new Enrollment(
                            student_id,
                            course_id,
                            date
                    );

            
            // اضافة داخل الداتابيس
            boolean success =
                    enrollmentdao.insertOne(e);

            if(success) {

                clear();

                viewHandle(event);

                showInfoAlert(
                        "Success",
                        "Enrollment Added Successfully"
                );

            } else {

                showWarningAlert(
                        "Duplicate",
                        "Enrollment Exists",
                        "Student already enrolled in this course"
                );
            }

        } else {

            showWarningAlert(
                    "Invalid Input",
                    "Missing Data",
                    "Please fill all fields"
                );
        }

    }

    
    
    @FXML
    private void updateHandle(ActionEvent event) {

        
        // الصف المختار من التابل
        Enrollment e =
                table.getSelectionModel()
                        .getSelectedItem();

        if(e == null) {

            showWarningAlert(
                    "No Selection",
                    "No Record Selected",
                    "Please select a row from table"
            );

        } else {

            
            // تعديل التاريخ
            e.setEnrollmentDate(
                    enrollmentDate.getValue().toString());

            boolean success =
                    enrollmentdao.updateOne(e);

            if(success) {

                showInfoAlert(
                        "Success",
                        "Enrollment Updated Successfully"
                );

                clear();

                viewHandle(event);
            }
        }

    }

    
    
    @FXML
    private void deleteHandle(ActionEvent event) {

        
        // الصف المختار
        Enrollment e =
                table.getSelectionModel()
                        .getSelectedItem();

        if(e == null) {

            showWarningAlert(
                    "No Selection",
                    "No Record Selected",
                    "Please select a row from table"
            );

        } else {

            
            // رسالة تأكيد قبل الحذف
            if(showConfirmationAlert(
                    "Delete Confirmation",
                    "Are you sure?",
                    "Do you want to delete this enrollment?"
            )) {

                enrollmentdao.deleteOne(e);

                clear();

                viewHandle(event);
            }
        }

    }


    @FXML
    private void quickSearchBooksHandle(ActionEvent event) {
        // جلب كل البيانات من الداتابيس لعرضها كاملة كأنه Refresh
        List<Enrollment> enrollments = enrollmentdao.findAll();
        if (enrollments != null) {
            table.getItems().setAll(enrollments); 
        }
    }

    @FXML
    private void searchByIdsHandle(ActionEvent event) {
        String input = studentIdField.getText().trim();
        
        if (input.isEmpty()) {
            showWarningAlert("Input Required", "Empty Field", "Please enter a Student ID to search.");
            return;
        }
        
        try {
            int studentId = Integer.parseInt(input);
            List<Enrollment> results = enrollmentdao.findByStudentId(studentId);
            
            if (results == null || results.isEmpty()) {
                table.getItems().clear(); // تنظيف الجدول إذا لم تكن هناك نتائج
                showInfoAlert("No Results", "No enrollments found for Student ID: " + studentId);
            } else {
                table.getItems().setAll(results); // عرض نتائج الطالب المحدد فقط
            }
        } catch (NumberFormatException e) {
            showWarningAlert("Invalid Input", "Format Error", "Student ID must be a valid number.");
        }
    }
    
    
    // بفحص اذا الحقول فاضية
    private boolean validateInputs() {

        if(studentIdField.getText().isEmpty()
                || courseIdField.getText().isEmpty()
                || enrollmentDate.getValue() == null)

            return false;

        return true;
    }

    
    
    // بتنظف الحقول
    private void clear() {

        studentIdField.clear();

        courseIdField.clear();

        enrollmentDate.setValue(null);
    }

    
    
    // رسالة تحذير
    private void showWarningAlert(
            String title,
            String header,
            String message
    ) {

        Alert alert =
                new Alert(Alert.AlertType.WARNING);

        alert.setTitle(title);

        alert.setHeaderText(header);

        alert.setContentText(message);

        alert.showAndWait();
    }

    
    
    // رسالة نجاح
    private void showInfoAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    
    
    // رسالة تأكيد
    private boolean showConfirmationAlert(
            String title,
            String header,
            String message
    ) {

        Alert alert =
                new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle(title);

        alert.setHeaderText(header);

        alert.setContentText(message);

        Optional<ButtonType> result =
                alert.showAndWait();

        if(result.isPresent()
                && result.get() == ButtonType.OK) {

            return true;
        }

        return false;
    }

}