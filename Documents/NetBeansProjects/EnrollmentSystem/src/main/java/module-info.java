//module com.mycompany.enrollmentsystem {
//    requires javafx.controls;
//    requires javafx.fxml;
//    requires java.sql;
//
//    opens views to javafx.fxml;
//    opens styles to javafx.graphics;
//    
//    opens controllers to javafx.fxml;
//
//    exports app; 
//}
module com.mycompany.enrollmentsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // هذا السطر يسمح لـ JavaFX بتشغيل ملفات الـ FXML والوصول للـ Controllers
    opens controllers to javafx.fxml;
    
    // هذا السطر يسمح لـ TableView بقراءة البيانات من الـ Model
    opens models to javafx.base, javafx.fxml;

    // السماح بالوصول لمجلد app لتشغيل Main
    opens app to javafx.fxml;

    exports com.mycompany.enrollmentsystem;
    exports app;
    exports models;
    exports controllers;
}