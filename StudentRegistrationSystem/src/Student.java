/**
 * Student.java
 * Model class representing a Student entity in the Student Registration System.
 * Adheres to standard OOP principles with full encapsulation (private attributes,
 * getters, setters, constructors).
 */
public class Student {
    private String rollNumber;
    private String fullName;
    private String email;
    private String mobile;
    private String gender;
    private String department;
    private String academicYear;
    private String dob;
    private String address;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(String rollNumber, String fullName, String email, String mobile,
                   String gender, String department, String academicYear,
                   String dob, String address) {
        this.rollNumber = rollNumber != null ? rollNumber.trim() : "";
        this.fullName = fullName != null ? fullName.trim() : "";
        this.email = email != null ? email.trim() : "";
        this.mobile = mobile != null ? mobile.trim() : "";
        this.gender = gender != null ? gender.trim() : "";
        this.department = department != null ? department.trim() : "";
        this.academicYear = academicYear != null ? academicYear.trim() : "";
        this.dob = dob != null ? dob.trim() : "";
        this.address = address != null ? address.trim() : "";
    }

    // Getters and Setters
    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNumber='" + rollNumber + '\'' +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", gender='" + gender + '\'' +
                ", department='" + department + '\'' +
                ", academicYear='" + academicYear + '\'' +
                ", dob='" + dob + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
