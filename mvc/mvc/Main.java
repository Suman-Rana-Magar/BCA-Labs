package GUI.mvc;

import GUI.mvc.controller.StudentController;
import GUI.mvc.model.StudentModel;
import GUI.mvc.view.StudentView;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // Start the GUI on Swing's Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {

            // 1. Create the Model (handles student data)
            StudentModel model = new StudentModel();

            // 2. Create the View (displays the GUI)
            StudentView view = new StudentView();

            // 3. Create the Controller (connects Model and View)
            StudentController controller =
                    new StudentController(model, view);

            // 4. Display the GUI
            view.setVisible(true);
        });
    }
}