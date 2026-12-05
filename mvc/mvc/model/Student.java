package GUI.mvc.model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String name;
    private String email;
    private String gender;
    private String department;
    private List<String> skills;
    private String semester;
    private String comments;
    private int completion;

    public Student(
            String name,
            String email,
            String gender,
            String department,
            List<String> skills,
            String semester,
            String comments,
            int completion) {

        this.name = name;
        this.email = email;
        this.gender = gender;
        this.department = department;

        // Make a copy so the original list cannot
        // unexpectedly modify this student's skills.
        this.skills = new ArrayList<>(skills);

        this.semester = semester;
        this.comments = comments;
        this.completion = completion;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getGender() {
        return gender;
    }

    public String getDepartment() {
        return department;
    }

    public List<String> getSkills() {
        return new ArrayList<>(skills);
    }

    public String getSemester() {
        return semester;
    }

    public String getComments() {
        return comments;
    }

    public int getCompletion() {
        return completion;
    }
}
