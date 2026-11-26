package JavaHomework3;



import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TodoApp extends Frame {

    private TextField input;
    private List display;
    private ArrayList<String> tasks;

    public TodoApp() {
        setTitle("To-Do List");
        setSize(420, 360);
        setLayout(new BorderLayout(8, 8));

        tasks = new ArrayList<String>();
        input = new TextField(24);
        display = new List();

        Panel top = new Panel();
        Button addButton = new Button("Add");
        Button deleteButton = new Button("Delete");

        top.add(input);
        top.add(addButton);

        add(top, BorderLayout.NORTH);
        add(display, BorderLayout.CENTER);
        add(deleteButton, BorderLayout.SOUTH);

        // 新增按鈕事件
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });

        // 按 Enter 也可以新增
        input.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });

        // 刪除按鈕事件
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = display.getSelectedIndex();

                if (index >= 0) {
                    tasks.remove(index);
                    display.remove(index);
                }
            }
        });

        // 關閉視窗
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    private void addTask() {
        String task = input.getText().trim();

        if (!task.isEmpty()) {
            tasks.add(task);
            display.add(task);
            input.setText("");
        }
    }

    public static void main(String[] args) {
        new TodoApp();
    }
}
