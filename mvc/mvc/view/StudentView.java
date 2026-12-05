package GUI.mvc.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentView extends JFrame {

    // ==========================================
    // REGISTRATION FORM COMPONENTS
    // ==========================================

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;

    private JRadioButton maleRadio;
    private JRadioButton femaleRadio;
    private JRadioButton otherRadio;

    private ButtonGroup genderGroup;

    private JComboBox<String> departmentCombo;

    private JCheckBox javaCheck;
    private JCheckBox pythonCheck;
    private JCheckBox cppCheck;
    private JCheckBox databaseCheck;

    private JList<String> semesterList;

    private JTextArea commentsArea;

    private JSlider completionSlider;
    private JProgressBar progressBar;

    private JButton registerButton;
    private JButton clearButton;

    // ==========================================
    // TABLE COMPONENTS
    // ==========================================

    private JTable studentTable;
    private DefaultTableModel tableModel;

    private JButton deleteButton;

    // ==========================================
    // MENU COMPONENTS
    // ==========================================

    private JMenuItem exitMenuItem;
    private JMenuItem aboutMenuItem;

    // ==========================================
    // STATUS BAR
    // ==========================================

    private JLabel statusLabel;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public StudentView() {

        setTitle("Student Registration Management System");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1100, 850);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(5, 5));

        // Create the menu bar.
        createMenuBar();

        // Create the heading.
        createHeader();

        // Create the registration form.
        JScrollPane registrationScrollPane =
                createRegistrationForm();

        // Create the registered students table.
        JPanel tablePanel = createStudentTable();

        // ======================================
        // SPLIT PANE
        // ======================================

        // Upper section: Registration form
        // Lower section: Registered students table

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                registrationScrollPane,
                tablePanel
        );

        // Initially give more space to the form.
        splitPane.setResizeWeight(0.60);

        // Set the initial divider position.
        splitPane.setDividerLocation(490);

        // Allow the user to expand/collapse sections.
        splitPane.setOneTouchExpandable(true);

        // Add the split pane to the center of the window.
        add(splitPane, BorderLayout.CENTER);

        // Create the bottom status bar.
        createStatusBar();
    }

    // ==========================================
    // MENU BAR
    // ==========================================

    private void createMenuBar() {

        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu fileMenu = new JMenu("File");

        exitMenuItem = new JMenuItem("Exit");

        fileMenu.add(exitMenuItem);

        // Help menu
        JMenu helpMenu = new JMenu("Help");

        aboutMenuItem = new JMenuItem("About");

        helpMenu.add(aboutMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    // ==========================================
    // HEADER
    // ==========================================

    private void createHeader() {

        JLabel heading = new JLabel(
                "STUDENT REGISTRATION MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        heading.setForeground(
                new Color(35, 75, 140)
        );

        heading.setBorder(
                BorderFactory.createEmptyBorder(
                        12, 5, 12, 5
                )
        );

        add(heading, BorderLayout.NORTH);
    }

    // ==========================================
    // REGISTRATION FORM
    // ==========================================

    private JScrollPane createRegistrationForm() {

        JPanel formPanel = new JPanel(new GridBagLayout());

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Student Registration Form"
                )
        );

        // --------------------------------------
        // NAME
        // --------------------------------------

        nameField = new JTextField(20);

        addFormRow(
                formPanel,
                0,
                "Student Name:",
                nameField
        );

        // --------------------------------------
        // EMAIL
        // --------------------------------------

        emailField = new JTextField(20);

        addFormRow(
                formPanel,
                1,
                "Email:",
                emailField
        );

        // --------------------------------------
        // PASSWORD
        // --------------------------------------

        passwordField = new JPasswordField(20);

        addFormRow(
                formPanel,
                2,
                "Password:",
                passwordField
        );

        // --------------------------------------
        // GENDER
        // --------------------------------------

        maleRadio = new JRadioButton("Male");

        femaleRadio = new JRadioButton("Female");

        otherRadio = new JRadioButton("Other");

        // ButtonGroup allows only one selection.
        genderGroup = new ButtonGroup();

        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);

        JPanel genderPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 5, 0)
        );

        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);

        addFormRow(
                formPanel,
                3,
                "Gender:",
                genderPanel
        );

        // --------------------------------------
        // DEPARTMENT
        // --------------------------------------

        String[] departments = {
                "Computer Engineering",
                "Civil Engineering",
                "Electrical Engineering",
                "Electronics Engineering",
                "Mechanical Engineering"
        };

        departmentCombo = new JComboBox<>(departments);

        addFormRow(
                formPanel,
                4,
                "Department:",
                departmentCombo
        );

        // --------------------------------------
        // SKILLS
        // --------------------------------------

        javaCheck = new JCheckBox("Java");

        pythonCheck = new JCheckBox("Python");

        cppCheck = new JCheckBox("C++");

        databaseCheck = new JCheckBox("Database");

        JPanel skillsPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 5, 0)
        );

        skillsPanel.add(javaCheck);
        skillsPanel.add(pythonCheck);
        skillsPanel.add(cppCheck);
        skillsPanel.add(databaseCheck);

        addFormRow(
                formPanel,
                5,
                "Skills:",
                skillsPanel
        );

        // --------------------------------------
        // SEMESTER
        // --------------------------------------

        String[] semesters = {
                "First Semester",
                "Second Semester",
                "Third Semester",
                "Fourth Semester",
                "Fifth Semester",
                "Sixth Semester",
                "Seventh Semester",
                "Eighth Semester"
        };

        semesterList = new JList<>(semesters);

        semesterList.setVisibleRowCount(3);

        semesterList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane semesterScrollPane =
                new JScrollPane(semesterList);

        addFormRow(
                formPanel,
                6,
                "Semester:",
                semesterScrollPane
        );

        // --------------------------------------
        // COMMENTS
        // --------------------------------------

        commentsArea = new JTextArea(3, 20);

        commentsArea.setLineWrap(true);

        commentsArea.setWrapStyleWord(true);

        JScrollPane commentsScrollPane =
                new JScrollPane(commentsArea);

        addFormRow(
                formPanel,
                7,
                "Comments:",
                commentsScrollPane
        );

        // --------------------------------------
        // COMPLETION SLIDER
        // --------------------------------------

        completionSlider = new JSlider(0, 100, 50);

        completionSlider.setMajorTickSpacing(25);

        completionSlider.setMinorTickSpacing(5);

        completionSlider.setPaintTicks(true);

        completionSlider.setPaintLabels(true);

        addFormRow(
                formPanel,
                8,
                "Course Completion:",
                completionSlider
        );

        // --------------------------------------
        // PROGRESS BAR
        // --------------------------------------

        progressBar = new JProgressBar(0, 100);

        progressBar.setValue(50);

        progressBar.setStringPainted(true);

        addFormRow(
                formPanel,
                9,
                "Progress:",
                progressBar
        );

        // --------------------------------------
        // REGISTER AND CLEAR BUTTONS
        // --------------------------------------

        registerButton = new JButton("Register Student");

        clearButton = new JButton("Clear Form");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 5)
        );

        buttonPanel.add(registerButton);

        buttonPanel.add(clearButton);

        GridBagConstraints buttonConstraints =
                new GridBagConstraints();

        buttonConstraints.gridx = 0;

        buttonConstraints.gridy = 10;

        buttonConstraints.gridwidth = 2;

        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;

        buttonConstraints.insets = new Insets(10, 8, 10, 8);

        formPanel.add(buttonPanel, buttonConstraints);

        // --------------------------------------
        // SCROLL PANE
        // --------------------------------------

        JScrollPane formScrollPane =
                new JScrollPane(formPanel);

        formScrollPane.setBorder(null);

        formScrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        formScrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        return formScrollPane;
    }

    // ==========================================
    // HELPER METHOD: ADD A FORM ROW
    // ==========================================

    private void addFormRow(
            JPanel panel,
            int row,
            String labelText,
            JComponent component) {

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = row;

        gbc.insets = new Insets(6, 10, 6, 10);

        gbc.anchor = GridBagConstraints.WEST;

        // Label column
        gbc.gridx = 0;

        gbc.weightx = 0.25;

        gbc.fill = GridBagConstraints.NONE;

        JLabel label = new JLabel(labelText);

        label.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        panel.add(label, gbc);

        // Input component column
        gbc.gridx = 1;

        gbc.weightx = 0.75;

        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(component, gbc);
    }

    // ==========================================
    // STUDENT TABLE
    // ==========================================

    private JPanel createStudentTable() {

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));

        tablePanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Registered Students"
                )
        );

        // Table column names
        String[] columns = {
                "Name",
                "Email",
                "Gender",
                "Department",
                "Semester",
                "Skills",
                "Completion",
                "Comments"
        };

        // Create a non-editable table model.
        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;
            }
        };

        // Create JTable.
        studentTable = new JTable(tableModel);

        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        studentTable.setRowHeight(25);

        // Prevent users from rearranging table columns.
        studentTable.getTableHeader().setReorderingAllowed(false);

        // Enable horizontal scrolling for all columns.
        studentTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        // Set reasonable column widths.
        int[] columnWidths = {
                120, 180, 80, 160,
                120, 150, 100, 200
        };

        for (int i = 0; i < columnWidths.length; i++) {

            studentTable.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(columnWidths[i]);
        }

        // Put the table inside a scroll pane.
        JScrollPane tableScrollPane =
                new JScrollPane(studentTable);

        tablePanel.add(
                tableScrollPane,
                BorderLayout.CENTER
        );

        // --------------------------------------
        // DELETE SELECTED BUTTON
        // --------------------------------------

        deleteButton = new JButton("Delete Selected");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.add(deleteButton);

        tablePanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        return tablePanel;
    }

    // ==========================================
    // STATUS BAR
    // ==========================================

    private void createStatusBar() {

        statusLabel = new JLabel("Ready");

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 10, 8, 10
                )
        );

        add(statusLabel, BorderLayout.SOUTH);
    }

    // ==========================================
    // TABLE OPERATIONS
    // ==========================================

    // Add a registered student's information to JTable.
    public void addStudentRow(Object[] rowData) {

        tableModel.addRow(rowData);
    }

    // Remove a student row from JTable.
    public void removeStudentRow(int row) {

        if (row >= 0 && row < tableModel.getRowCount()) {

            tableModel.removeRow(row);
        }
    }

    public JTable getStudentTable() {

        return studentTable;
    }

    // ==========================================
    // PROGRESS BAR
    // ==========================================

    public void updateProgress(int value) {

        progressBar.setValue(value);

        progressBar.setString(value + "%");
    }

    // ==========================================
    // STATUS MESSAGE
    // ==========================================

    public void updateStatus(String message) {

        statusLabel.setText(message);
    }

    // ==========================================
    // CLEAR FORM
    // ==========================================

    public void clearForm() {

        nameField.setText("");

        emailField.setText("");

        passwordField.setText("");

        genderGroup.clearSelection();

        departmentCombo.setSelectedIndex(0);

        javaCheck.setSelected(false);

        pythonCheck.setSelected(false);

        cppCheck.setSelected(false);

        databaseCheck.setSelected(false);

        semesterList.clearSelection();

        commentsArea.setText("");

        completionSlider.setValue(50);

        updateProgress(50);
    }

    // ==========================================
    // DIALOG BOXES
    // ==========================================

    public void showMessage(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Information",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public boolean confirmAction(String message) {

        int result = JOptionPane.showConfirmDialog(
                this,
                message,
                "Confirm Action",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        return result == JOptionPane.YES_OPTION;
    }

    // ==========================================
    // GETTERS FOR CONTROLLER
    // ==========================================

    public JTextField getNameField() {
        return nameField;
    }

    public JTextField getEmailField() {
        return emailField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public JRadioButton getMaleRadio() {
        return maleRadio;
    }

    public JRadioButton getFemaleRadio() {
        return femaleRadio;
    }

    public JRadioButton getOtherRadio() {
        return otherRadio;
    }

    public JComboBox<String> getDepartmentCombo() {
        return departmentCombo;
    }

    public JCheckBox getJavaCheck() {
        return javaCheck;
    }

    public JCheckBox getPythonCheck() {
        return pythonCheck;
    }

    public JCheckBox getCppCheck() {
        return cppCheck;
    }

    public JCheckBox getDatabaseCheck() {
        return databaseCheck;
    }

    public JList<String> getSemesterList() {
        return semesterList;
    }

    public JTextArea getCommentsArea() {
        return commentsArea;
    }

    public JSlider getCompletionSlider() {
        return completionSlider;
    }

    public JButton getRegisterButton() {
        return registerButton;
    }

    public JButton getClearButton() {
        return clearButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JMenuItem getExitMenuItem() {
        return exitMenuItem;
    }

    public JMenuItem getAboutMenuItem() {
        return aboutMenuItem;
    }
}
