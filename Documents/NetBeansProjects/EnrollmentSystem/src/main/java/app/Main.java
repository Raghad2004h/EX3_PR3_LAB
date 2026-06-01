package app;

import config.DBConnection;
import java.sql.SQLException;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author raghad haniya 220221528
 */
public class Main extends Application{
    
    public static void main(String[] args){
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/main.fxml"));

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Student Course Enrollment System");
        stage.show();
    }

    @Override
    public void stop() {

        try {

            DBConnection
                    .getInstance()
                    .closeConnection();

        } catch (SQLException ex) {

            System.out.println(ex.getMessage());
        }
    }

}
