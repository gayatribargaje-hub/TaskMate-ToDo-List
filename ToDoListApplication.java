
import javax.swing.*;
import java.awt.*;

public class ToDoListApplication extends JFrame {

    DefaultListModel<String> model = new DefaultListModel<>();
    JList<String> list = new JList<>(model);
    JTextField taskField = new JTextField(18);

    ToDoListApplication() {

        setTitle("My To-Do List");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("MY TO-DO LIST", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JButton add = new JButton("Add Task");
        JButton complete = new JButton("Mark Complete");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear All");

        JPanel input = new JPanel();
        input.add(new JLabel("Enter Task:"));
        input.add(taskField);
        input.add(add);
        add(input, BorderLayout.PAGE_START);

        list.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        buttons.add(complete);
        buttons.add(delete);
        buttons.add(clear);
        add(buttons, BorderLayout.SOUTH);

        add.addActionListener(e -> {
            String task = taskField.getText().trim();
            if (!task.isEmpty()) {
                model.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter a task!");
            }
        });

        complete.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i != -1 && !model.get(i).startsWith("✓ ")) {
                model.set(i, "✓ " + model.get(i));
            }
        });

        delete.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i != -1) model.remove(i);
        });

        clear.addActionListener(e -> model.clear());

        setVisible(true);
    }

    public static void main(String[] args) {
        new ToDoListApplication();
    }
}
