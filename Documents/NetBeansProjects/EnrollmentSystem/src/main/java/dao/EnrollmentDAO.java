package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.Enrollment;

/**
 *
 * @author raghad haniya 220221528
 */
public class EnrollmentDAO {

    // بترجع كل الصفوف الي عندي
    public List<Enrollment> findAll() {

        List<Enrollment> list = new ArrayList<>();

        try {

            Connection conn
                    = DBConnection.getInstance().getConnection();

            String sql = "SELECT * FROM enrollment";

            // object بنفذ اوامر sql
            Statement stat
                    = conn.createStatement();

            // بيحفظ النتائج القادمة من sql
            ResultSet rs
                    = stat.executeQuery(sql);

            while (rs.next()) {

                Integer enrollment_id
                        = rs.getInt("enrollment_id");

                Integer student_id
                        = rs.getInt("student_id");

                Integer course_id
                        = rs.getInt("course_id");

                java.sql.Date sqlDate = rs.getDate("enrollment_date");
                String enrollment_date = (sqlDate != null) ? sqlDate.toString() : "";

                // انشاء object جديد من enrollment
                Enrollment e
                        = new Enrollment(
                                enrollment_id,
                                student_id,
                                course_id,
                                enrollment_date
                        );

                // اضافة object داخل list
                list.add(e);
            }

        } catch (SQLException ex) {

            System.out.println(ex.getMessage());
        }
        System.out.println(list);
        return list;
    }

    // بيضيف صف جديد
    public boolean insertOne(Enrollment e) {

        try {

            Connection conn
                    = DBConnection.getInstance().getConnection();

            // بفحص اذا الطالب مسجل بنفس المساق مسبقا
            String checkSql
                    = "SELECT * FROM enrollment WHERE student_id=? AND course_id=?";

            PreparedStatement checkPs
                    = conn.prepareStatement(checkSql);

            checkPs.setInt(1, e.getStudentId());

            checkPs.setInt(2, e.getCourseId());

            ResultSet rs
                    = checkPs.executeQuery();

            // اذا موجود مسبقا ما بضيفه
            if (rs.next()) {

                return false;
            }

            // sql insert
            PreparedStatement ps
                    = conn.prepareStatement(
                            "INSERT INTO enrollment(student_id,course_id,enrollment_date) VALUES(?,?,?)"
                    );

            ps.setInt(1, e.getStudentId());

            ps.setInt(2, e.getCourseId());

            ps.setString(3, e.getEnrollmentDate());

            // تنفيذ الاضافة
            ps.executeUpdate();

            return true;

        } catch (SQLException ex) {

            System.out.println(ex.getMessage());
        }

        return false;
    }

    // بتعدل تاريخ التسجيل
    public boolean updateOne(Enrollment e) {

        String sql = "UPDATE enrollment SET enrollment_date=? WHERE enrollment_id=?";

        // استخدام try-with-resources لضمان إغلاق Connection و PreparedStatement تلقائياً
        try (Connection conn = DBConnection.getInstance().getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getEnrollmentDate());
            ps.setInt(2, e.getEnrollmentId());

            // عدد الصفوف الي اتعدلت
            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException ex) {
            // طباعة الخطأ في الكونسول لتسهيل التتبع
            System.err.println("Error in updateOne: " + ex.getMessage());
        }

        return false;
    }

    // بحذف صف من الجدول
    public boolean deleteOne(Enrollment e) {

        String sql = "DELETE FROM enrollment WHERE enrollment_id=?";

        // استخدام try-with-resources لضمان إغلاق الموارد بشكل آمن
        try (Connection conn = DBConnection.getInstance().getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getEnrollmentId());

            // عدد الصفوف الي انحذفت
            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException ex) {
            // طباعة الخطأ بالتفصيل في حال فشل الحذف
            System.err.println("Error in deleteOne: " + ex.getMessage());
        }

        return false;
    }

    // دالة للبحث عن تسجيلات طالب محدد بواسطة رقمه الجامعي
    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollment WHERE student_id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Enrollment e = new Enrollment(
                            rs.getInt("enrollment_id"),
                            rs.getInt("student_id"),
                            rs.getInt("course_id"),
                            rs.getDate("enrollment_date") != null ? rs.getDate("enrollment_date").toString() : ""
                    );
                    list.add(e);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error in findByStudentId: " + ex.getMessage());
        }
        return list;
    }

}