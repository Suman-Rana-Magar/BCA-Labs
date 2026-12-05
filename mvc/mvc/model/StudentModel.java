package GUI.mvc.model;

import java.util.ArrayList;
import java.util.List;

public class StudentModel {

    // Stores all registered students.
    private List<Student> students;

    public StudentModel() {

        students = new ArrayList<>();
    }

    // Add a new student to the collection.
    public void addStudent(Student student) {

        students.add(student);
    }

    // Return a copy of the student collection.
    public List<Student> getAllStudents() {

        return new ArrayList<>(students);
    }

    // Return the total number of registered students.
    public int getStudentCount() {

        return students.size();
    }

    // Remove a student using the selected row index.
    public boolean removeStudent(int index) {

        if (index >= 0 && index < students.size()) {

            students.remove(index);

            return true;
        }

        return false;
    }
}
