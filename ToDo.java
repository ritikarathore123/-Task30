import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp {

    private DefaultListModel<String> taskListModel; // model for JList
    private JList<String> taskList; // list to display tasks
    private JTextField taskField; // input field
    private JButton addButton, deleteButton; // buttons

    public ToDoApp() {
        // Create main frame
        JFrame frame = new JFrame("To-Do List App");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Top panel with text field and add button
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        taskField = new JTextField(20);
        addButton = new JButton("Add Task");

        topPanel.add(taskField);
        topPanel.add(addButton);

        frame.add(topPanel, BorderLayout.NORTH);

        // Center panel with task list
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        JScrollPane scrollPane = new JScrollPane(taskList);

        frame.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with delete button
        JPanel bottomPanel = new JPanel();
        deleteButton = new JButton("Delete Selected");
        bottomPanel.add(deleteButton);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String task = taskField.getText().trim();
                if (!task.isEmpty()) {
                    taskListModel.addElement(task);
                    taskField.setText(""); // clear input
                } else {
                    JOptionPane.showMessageDialog(frame, "Please enter a task!");
                }
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = taskList.getSelectedIndex();
                if (selectedIndex != -1) {
                    taskListModel.remove(selectedIndex);
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a task to delete!");
                }
            }
        });

        // Make frame visible
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new ToDoApp();
    }
}