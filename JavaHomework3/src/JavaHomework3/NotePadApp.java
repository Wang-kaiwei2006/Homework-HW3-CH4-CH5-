package JavaHomework3;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class NotePadApp extends Frame {

    private TextArea editor;

    public NotePadApp() {
        setTitle("Simple Notepad");
        setSize(600, 420);
        setLayout(new BorderLayout());

        editor = new TextArea();
        add(editor, BorderLayout.CENTER);

        Panel panel = new Panel();

        Button openButton = new Button("Open");
        Button saveButton = new Button("Save");

        panel.add(openButton);
        panel.add(saveButton);

        add(panel, BorderLayout.NORTH);

        // 開啟檔案
        openButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openFile();
            }
        });

        // 儲存檔案
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveFile();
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

    private void openFile() {

        FileDialog dialog =
            new FileDialog(this, "Open File", FileDialog.LOAD);

        dialog.setVisible(true);

        if (dialog.getFile() == null) {
            return;
        }

        File file = new File(
            dialog.getDirectory(),
            dialog.getFile()
        );

        try (BufferedReader reader = new BufferedReader(
            new InputStreamReader(
                new FileInputStream(file),
                StandardCharsets.UTF_8))) {

            StringBuilder content = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line)
                       .append(System.lineSeparator());
            }

            editor.setText(content.toString());

        } catch (IOException ex) {
            setTitle("Open Error: " + ex.getMessage());
        }
    }

    private void saveFile() {

        FileDialog dialog =
            new FileDialog(this, "Save File", FileDialog.SAVE);

        dialog.setFile("notes.txt");
        dialog.setVisible(true);

        if (dialog.getFile() == null) {
            return;
        }

        File file = new File(
            dialog.getDirectory(),
            dialog.getFile()
        );

        try (BufferedWriter writer = new BufferedWriter(
            new OutputStreamWriter(
                new FileOutputStream(file),
                StandardCharsets.UTF_8))) {

            writer.write(editor.getText());

            setTitle("File Saved Successfully");

        } catch (IOException ex) {
            setTitle("Save Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new NotePadApp();
    }
}
