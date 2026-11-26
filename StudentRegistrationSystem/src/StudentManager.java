import java.util.ArrayList;
import java.util.List;

/**
 * StudentManager.java
 * Business logic and in-memory data management layer.
 * Manages the collection of Student objects using an ArrayList<Student>.
 */
public class StudentManager {
    private final ArrayList<Student> studentList;

    public StudentManager() {
        this.studentList = new ArrayList<>();
        seedInitialData();
    }

    /**
     * Seeds initial realistic student records so examiners can immediately
     * test search, delete, and view functionality upon launching the app.
     */
    private void seedInitialData() {
        studentList.add(new Student(
                "CS101",
                "Aarav Sharma",
                "aarav.sharma@example.com",
                "9876543210",
                "Male",
                "Computer",
                "Third Year",
                "2003-05-14",
                "Flat 402, Sunshine Heights, Pune"
        ));
        studentList.add(new Student(
                "IT102",
                "Priya Patel",
                "priya.patel@example.com",
                "9123456780",
                "Female",
                "IT",
                "Second Year",
                "2004-09-22",
                "B-12, Green Park Avenue, Mumbai"
        ));
        studentList.add(new Student(
                "ME103",
                "Rohan Kulkarni",
                "rohan.kulkarni@example.com",
                "9822012345",
                "Male",
                "Mechanical",
                "Fourth Year",
                "2002-11-30",
                "Plot 15, Shivajinagar, Nagpur"
        ));
        studentList.add(new Student(
                "CV104",
                "Ananya Deshmukh",
                "ananya.d@example.com",
                "9405123456",
                "Female",
                "Civil",
                "First Year",
                "2005-02-18",
                "7A, Royal Residency, Nashik"
        ));
        studentList.add(new Student(
                "ET105",
                "Aditya Verma",
                "aditya.verma@example.com",
                "9988776655",
                "Male",
                "ENTC",
                "Third Year",
                "2003-08-09",
                "Sai Krupa Niwas, Kothrud, Pune"
        ));
    }

    /**
     * Adds a new student to the in-memory list.
     * @param student The student object to add.
     * @return true if added successfully, false if duplicate roll number exists.
     */
    public boolean addStudent(Student student) {
        if (student == null || isRollNumberExists(student.getRollNumber())) {
            return false;
        }
        studentList.add(student);
        return true;
    }

    /**
     * Returns a copy of all registered students.
     * @return List of all students.
     */
    public ArrayList<Student> getAllStudents() {
        return new ArrayList<>(studentList);
    }

    /**
     * Searches students by roll number or name (case-insensitive substring match).
     * @param query Search query string.
     * @return List of matching students.
     */
    public ArrayList<Student> searchStudents(String query) {
        ArrayList<Student> results = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return getAllStudents();
        }

        String lowerQuery = query.trim().toLowerCase();
        for (Student s : studentList) {
            boolean matchesRoll = s.getRollNumber().toLowerCase().contains(lowerQuery);
            boolean matchesName = s.getFullName().toLowerCase().contains(lowerQuery);
            if (matchesRoll || matchesName) {
                results.add(s);
            }
        }
        return results;
    }

    /**
     * Deletes a student with the given roll number.
     * @param rollNumber Roll number of student to remove.
     * @return true if removed, false otherwise.
     */
    public boolean deleteStudent(String rollNumber) {
        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            return false;
        }
        String target = rollNumber.trim();
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getRollNumber().equalsIgnoreCase(target)) {
                studentList.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a student with the given roll number already exists.
     * @param rollNumber Roll number to verify.
     * @return true if duplicate exists, false otherwise.
     */
    public boolean isRollNumberExists(String rollNumber) {
        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            return false;
        }
        String target = rollNumber.trim();
        for (Student s : studentList) {
            if (s.getRollNumber().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the total count of registered students.
     * @return Count of students.
     */
    public int getTotalCount() {
        return studentList.size();
    }

    /**
     * Returns student count by department for dashboard analytics.
     * @param department Department name.
     * @return Count of students in that department.
     */
    public int getCountByDepartment(String department) {
        int count = 0;
        for (Student s : studentList) {
            if (s.getDepartment().equalsIgnoreCase(department)) {
                count++;
            }
        }
        return count;
    }
}
