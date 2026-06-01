package models;

/**
 *
 * @author raghad 220221528
 */

// هاد الكلاس هو صف من جدول enrollment
public class Enrollment {

    private int enrollmentId;
    private int studentId;
    private int courseId;
    private String enrollmentDate;

    
    
    public Enrollment() {}

    
    
    // هاد لما نضيف تسجيل جديد
    public Enrollment(
            int studentId,
            int courseId,
            String enrollmentDate
    ) {

        this.studentId = studentId;

        this.courseId = courseId;

        this.enrollmentDate = enrollmentDate;
    }

    
    
    // هاد لما نقرأ البيانات من الداتا بيس
    public Enrollment(
            int enrollmentId,
            int studentId,
            int courseId,
            String enrollmentDate
    ) {

        this.enrollmentId = enrollmentId;

        this.studentId = studentId;

        this.courseId = courseId;

        this.enrollmentDate = enrollmentDate;
    }

    
    
    public int getEnrollmentId() {

        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {

        this.enrollmentId = enrollmentId;
    }

    
    
    public int getStudentId() {

        return studentId;
    }

    public void setStudentId(int studentId) {

        this.studentId = studentId;
    }

    
    
    public int getCourseId() {

        return courseId;
    }

    public void setCourseId(int courseId) {

        this.courseId = courseId;
    }

    
    
    public String getEnrollmentDate() {

        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {

        this.enrollmentDate = enrollmentDate;
    }

    
    
    @Override
    public String toString() {

        return
               "enrollmentId="   + enrollmentId   +
               ", studentId="    + studentId      +
               ", courseId="     + courseId       +
               ", enrollmentDate="+ enrollmentDate + "\n";
    }

}