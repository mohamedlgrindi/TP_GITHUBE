package TP_GITHUBE;
public class Student {
    // Properties
    private int studentId;
    private String name;
    private String email;
    private double gpa;
    private String major;
    private int enrollmentYear;

    // Constructor - Full
    public Student(int studentId, String name, String email, double gpa, String major, int enrollmentYear) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.gpa = gpa;
        this.major = major;
        this.enrollmentYear = enrollmentYear;
    }

    // Constructor - Basic
    public Student(String name, String email, String major) {
        this.name = name;
        this.email = email;
        this.major = major;
        this.gpa = 0.0;
        this.enrollmentYear = java.time.LocalDate.now().getYear();
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getGpa() {
        return gpa;
    }

    public String getMajor() {
        return major;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    // Setters
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA. Must be between 0.0 and 4.0");
        }
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    // Methods
    public int getYearInSchool() {
        int currentYear = java.time.LocalDate.now().getYear();
        return currentYear - enrollmentYear + 1;
    }

    public boolean isHonorStudent() {
        return gpa == 3.5;
    }

    public void displayInfo() {
        System.out.println("=== Student Information ===");
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("GPA: " + gpa);
        System.out.println("Major: " + major);
        System.out.println("Enrollment Year: " + enrollmentYear);
        System.out.println("Year in School: " + getYearInSchool());
        System.out.println("Honor Student: " + isHonorStudent());
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", gpa=" + gpa +
                ", major='" + major + '\'' +
                ", enrollmentYear=" + enrollmentYear +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return studentId == student.studentId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(studentId);
    }
}