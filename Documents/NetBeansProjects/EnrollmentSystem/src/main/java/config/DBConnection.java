package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author raghad haniya 220221528
 */

// هاد الكلاس مسؤول عن ربط المشروع بالداتابيس
public class DBConnection {

    
    // Singleton Pattern
    // يعني يكون عندنا نسخة واحدة فقط من الاتصال
    private static DBConnection instance;

    
    
    // رابط قاعدة البيانات
    private static final String URL =
            "jdbc:mysql://localhost:3306/enrollment_system?useUnicode=true&characterEncoding=UTF-8";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "";

    
    
    // هاد المتغير بيخزن الاتصال
    private Connection conn;

    
    
    private DBConnection() {

        try {

            
            // تحميل mysql driver
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException ex) {

            System.out.println(ex.getMessage());
        }

    }

    
    
    public static DBConnection getInstance() {

        
        // اذا ما في object مسبقا بننشئ object جديد
        if(instance == null)

            instance = new DBConnection();

        
        // برجع نفس ال object بكل مرة
        return instance;
    }

    
    
    // synchronized عشان لو اكثر من thread طلب الاتصال
    // ما يصير تعارض بينهم
    public synchronized Connection getConnection()
            throws SQLException {

        
        // اذا الاتصال مش موجود او مسكر
        // بننشئ اتصال جديد
        if(conn == null || conn.isClosed()) {

            conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );
        }

        return conn;
    }

    
    
    // هاي لاغلاق الاتصال عند الانتهاء
    public synchronized void closeConnection()
            throws SQLException {

        if(conn != null) {

            if(!conn.isClosed()) {

                conn.close();
            }
        }
    }

}