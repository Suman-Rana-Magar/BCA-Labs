package GUI.mvc.controller;

import GUI.mvc.model.Student;
import GUI.mvc.model.StudentModel;
import GUI.mvc.view.StudentView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StudentController {

    private StudentModel model;
    private StudentView view;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public StudentController(
            StudentModel model,
            StudentView view) {

        this.model = model;

        this.view = view;

        // Register all event listeners.
        registerEventListeners();
    }

    // ==========================================
    // EVENT LISTENERS
    // ==========================================

    private void registerEventListeners() {

        // Register student.
        view.getRegisterButton().addActionListener(
                e -> registerStudent()
        );

        // Clear form.
        view.getClearButton().addActionListener(
                e -> clearForm()
        );

        // Delete selected student.
        view.getDeleteButton().addActionListener(
                e -> deleteStudent()
        );

        // Update progress bar when slider changes.
        view.getCompletionSlider().addChangeListener(
                e -> updateProgress()
        );

        // Exit menu item.
        view.getExitMenuItem().addActionListener(
                e -> exitApplication()
        );

        // About menu item.
        view.getAboutMenuItem().addActionListener(
                e -> showAbout()
        );
    }

    // ==========================================
    // REGISTER STUDENT
    // ==========================================

    private void registerStudent() {

        // --------------------------------------
        // 1. GET INPUT VALUES
        // --------------------------------------

        String name =
                view.getNameField().getText().trim();

        String email =
                view.getEmailField().getText().trim();

        char[] password =
                view.getPasswordField().getPassword();

        // --------------------------------------
        // 2. VALIDATE INPUTS
        // --------------------------------------

        try {

            // Name validation.
            if (name.isEmpty()) {

                view.showError("Please enter the student's name.");

                return;
            }

            // Email validation.
            if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                view.showError("Please enter a valid email address.");

                return;
            }

            // Password validation.
            if (password.length < 6) {

                view.showError(
                        "Password must contain at least 6 characters."
                );

                return;
            }

            // Gender validation.
            String gender = "";

            if (view.getMaleRadio().isSelected()) {

                gender = "Male";

            } else if (view.getFemaleRadio().isSelected()) {

                gender = "Female";

            } else if (view.getOtherRadio().isSelected()) {

                gender = "Other";
            }

            if (gender.isEmpty()) {

                view.showError("Please select a gender.");

                return;
            }

            // Semester validation.
            String semester =
                    view.getSemesterList().getSelectedValue();

            if (semester == null) {

                view.showError("Please select a semester.");

                return;
            }

            // ----------------------------------
            // 3. COLLECT SELECTED SKILLS
            // ----------------------------------

            List<String> skills = new ArrayList<>();

            if (view.getJavaCheck().isSelected()) {
                skills.add("Java");
            }

            if (view.getPythonCheck().isSelected()) {
                skills.add("Python");
            }

            if (view.getCppCheck().isSelected()) {
                skills.add("C++");
            }

            if (view.getDatabaseCheck().isSelected()) {
                skills.add("Database");
            }

            if (skills.isEmpty()) {

                view.showError(
                        "Please select at least one skill."
                );

                return;
            }

            // ----------------------------------
            // 4. GET REMAINING VALUES
            // ----------------------------------

            String department =
                    (String) view.getDepartmentCombo()
                            .getSelectedItem();

            String comments =
                    view.getCommentsArea().getText().trim();

            int completion =
                    view.getCompletionSlider().getValue();

            // ----------------------------------
            // 5. CREATE STUDENT OBJECT
            // ----------------------------------

            // The password is only validated for this
            // demonstration. It is not stored in Student.
            Student student = new Student(
                    name,
                    email,
                    gender,
                    department,
                    skills,
                    semester,
                    comments,
                    completion
            );

            // ----------------------------------
            // 6. ADD STUDENT TO MODEL
            // ----------------------------------

            model.addStudent(student);

            // ----------------------------------
            // 7. DISPLAY STUDENT IN JTable
            // ----------------------------------

            Object[] rowData = {
                    student.getName(),
                    student.getEmail(),
                    student.getGender(),
                    student.getDepartment(),
                    student.getSemester(),
                    String.join(", ", student.getSkills()),
                    student.getCompletion() + "%",
                    student.getComments()
            };

            view.addStudentRow(rowData);

            // ----------------------------------
            // 8. UPDATE STATUS
            // ----------------------------------

            view.updateStatus(
                    "Student registered successfully. Total students: "
                            + model.getStudentCount()
            );

            // ----------------------------------
            // 9. SHOW SUCCESS MESSAGE
            // ----------------------------------

            view.showMessage(
                    "Student registered successfully!"
            );

            // ----------------------------------
            // 10. CLEAR FORM
            // ----------------------------------

            view.clearForm();

        } finally {

            // Clear the password from the local character array.
            Arrays.fill(password, '\0');

            // Clear the password field in the GUI as well.
            view.getPasswordField().setText("");
        }
    }

    // ==========================================
    // DELETE STUDENT
    // ==========================================

    private void deleteStudent() {

        // Get the selected row from JTable.
        int selectedRow =
                view.getStudentTable().getSelectedRow();

        // Check whether a row is selected.
        if (selectedRow == -1) {

            view.showMessage(
                    "Please select a student from the table first."
            );

            return;
        }

        // Ask the user for confirmation.
        boolean confirmed = view.confirmAction(
                "Are you sure you want to delete the selected student?"
        );

        if (confirmed) {

            // Remove from Model.
            boolean removed =
                    model.removeStudent(selectedRow);

            if (removed) {

                // Remove from JTable.
                view.removeStudentRow(selectedRow);

                // Update status.
                view.updateStatus(
                        "Student deleted successfully. Remaining students: "
                                + model.getStudentCount()
                );

                view.showMessage(
                        "Selected student deleted successfully."
                );
            }
        }
    }

    // ==========================================
    // CLEAR FORM
    // ==========================================

    private void clearForm() {

        view.clearForm();

        view.updateStatus("Form cleared.");
    }

    // ==========================================
    // UPDATE PROGRESS BAR
    // ==========================================

    private void updateProgress() {

        int value =
                view.getCompletionSlider().getValue();

        view.updateProgress(value);
    }

    // ==========================================
    // EXIT APPLICATION
    // ==========================================

    private void exitApplication() {

        boolean confirmed = view.confirmAction(
                "Are you sure you want to exit the application?"
        );

        if (confirmed) {

            System.exit(0);
        }
    }

    // ==========================================
    // ABOUT
    // ==========================================

    private void showAbout() {

        view.showMessage(
                "Student Registration Management System\n"
                + "Developed using Java Swing and MVC Architecture."
        );
    }
}
