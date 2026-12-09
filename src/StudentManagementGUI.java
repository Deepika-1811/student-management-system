
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class StudentManagementGUI extends JFrame {

    private final StudentDAO dao = new StudentDAO();

    private JTextField nameField, emailField;
    private JTextField departmentField, ageField;
    private JTextField phoneField, courseField;
    private JTextField addressField, searchField;

    private JComboBox<String> genderBox, yearBox;

    private JTable studentTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    private JLabel totalValue, departmentValue;
    private JLabel averageAgeValue, statusLabel;

    private final Color PURPLE = new Color(92, 72, 190);
    private final Color DARK = new Color(39, 32, 79);
    private final Color BLUE = new Color(61, 112, 210);
    private final Color TEAL = new Color(0, 151, 145);
    private final Color ORANGE = new Color(218, 126, 65);
    private final Color RED = new Color(204, 75, 91);
    private final Color GREEN = new Color(34, 153, 105);
    private final Color BG = new Color(244, 242, 251);
    private final Color TEXT = new Color(48, 43, 68);

    public StudentManagementGUI() {

        setTitle("Student Management Portal");
        setSize(1250, 850);
        setMinimumSize(new Dimension(1000, 720));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        loadStudents();
    }

    private void createGUI() {

        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // HEADER
        JPanel header = new GradientPanel(DARK, PURPLE);
        header.setLayout(new BorderLayout());
        header.setBorder(
            BorderFactory.createEmptyBorder(24, 30, 24, 30)
        );

        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setOpaque(false);

        JLabel title = new JLabel("STUDENT MANAGEMENT PORTAL");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Smart Student Information Management | Java + MySQL"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(225, 220, 250));

        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // MAIN
        JPanel main = new JPanel(new BorderLayout(16, 16));
        main.setBackground(BG);
        main.setBorder(
            BorderFactory.createEmptyBorder(18, 22, 18, 22)
        );

        // STATISTICS
        JPanel cards = new JPanel(new GridLayout(1, 3, 16, 0));
        cards.setBackground(BG);

        totalValue = new JLabel("0");
        departmentValue = new JLabel("0");
        averageAgeValue = new JLabel("0");

        cards.add(createCard(
            "TOTAL STUDENTS", totalValue, BLUE, "USERS"
        ));

        cards.add(createCard(
            "DEPARTMENTS", departmentValue, TEAL, "ACADEMIC"
        ));

        cards.add(createCard(
            "AVERAGE AGE", averageAgeValue, ORANGE, "STATISTICS"
        ));

        // FORM
        JPanel form = new JPanel(new GridLayout(5, 4, 14, 12));
        form.setBackground(Color.WHITE);
        form.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(
                        new Color(220, 215, 238)
                    ),
                    "  STUDENT INFORMATION  "
                ),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)
            )
        );

        nameField = new JTextField();
        emailField = new JTextField();
        departmentField = new JTextField();
        ageField = new JTextField();
        phoneField = new JTextField();
        courseField = new JTextField();
        addressField = new JTextField();

        genderBox = new JComboBox<>(
            new String[]{
                "Select Gender", "Male", "Female", "Other"
            }
        );

        yearBox = new JComboBox<>(
            new String[]{
                "Select Year", "1", "2", "3", "4"
            }
        );

        addFormField(form, "Student Name", nameField);
        addFormField(form, "Email Address", emailField);

        addFormField(form, "Department", departmentField);
        addFormField(form, "Age", ageField);

        addFormField(form, "Phone Number", phoneField);
        addFormField(form, "Gender", genderBox);

        addFormField(form, "Course", courseField);
        addFormField(form, "Year of Study", yearBox);

        addFormField(form, "Address", addressField);

        // ACTION BUTTONS
        JButton addBtn = createButton(
            "+ Add Student", GREEN
        );

        JButton updateBtn = createButton(
            "Update", BLUE
        );

        JButton deleteBtn = createButton(
            "Delete", RED
        );

        JButton clearBtn = createButton(
            "Clear", new Color(104, 104, 125)
        );

        JButton refreshBtn = createButton(
            "Refresh", TEAL
        );

        JPanel actions = new JPanel(new FlowLayout(
            FlowLayout.CENTER, 10, 8
        ));

        actions.setBackground(BG);
        actions.add(addBtn);
        actions.add(updateBtn);
        actions.add(deleteBtn);
        actions.add(clearBtn);
        actions.add(refreshBtn);

        JPanel formArea = new JPanel(new BorderLayout(10, 10));
        formArea.setBackground(BG);
        formArea.add(form, BorderLayout.CENTER);
        formArea.add(actions, BorderLayout.SOUTH);

        // TABLE
        tableModel = new DefaultTableModel(
            new String[]{
                "ID", "Name", "Email", "Department",
                "Age", "Phone", "Gender", "Course",
                "Year", "Address"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);

        studentTable.setRowHeight(32);
        studentTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        studentTable.setAutoResizeMode(
            JTable.AUTO_RESIZE_OFF
        );

        studentTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        studentTable.setBackground(Color.WHITE);
        studentTable.setForeground(TEXT);
        studentTable.setSelectionBackground(
            new Color(224, 218, 250)
        );
        studentTable.setSelectionForeground(DARK);
        studentTable.setGridColor(
            new Color(230, 226, 240)
        );

        int[] widths = {
            50, 130, 190, 110, 55,
            120, 85, 130, 65, 200
        };

        for (int i = 0; i < widths.length; i++) {
            studentTable.getColumnModel()
                .getColumn(i)
                .setPreferredWidth(widths[i]);
        }

        studentTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        studentTable.getTableHeader().setBackground(DARK);
        studentTable.getTableHeader().setForeground(Color.WHITE);
        studentTable.getTableHeader().setOpaque(true);
        studentTable.getTableHeader().setPreferredSize(
            new Dimension(0, 40)
        );

        sorter = new TableRowSorter<>(tableModel);
        studentTable.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(studentTable);
        scroll.setPreferredSize(new Dimension(1100, 260));
        scroll.setBorder(
            BorderFactory.createTitledBorder("  STUDENT RECORDS  ")
        );
        scroll.getViewport().setBackground(Color.WHITE);

        // SEARCH
        searchField = new JTextField(20);
        searchField.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        JButton searchBtn = createButton("Search", BLUE);
        JButton showAllBtn = createButton("Show All", PURPLE);
        JButton exportBtn = createButton("Export CSV", GREEN);

        JPanel searchPanel = new JPanel(new FlowLayout(
            FlowLayout.LEFT, 10, 10
        ));

        searchPanel.setBackground(Color.WHITE);
        searchPanel.add(new JLabel("Search Students:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(showAllBtn);
        searchPanel.add(exportBtn);

        JPanel tableArea = new JPanel(new BorderLayout(8, 8));
        tableArea.setBackground(BG);
        tableArea.add(searchPanel, BorderLayout.NORTH);
        tableArea.add(scroll, BorderLayout.CENTER);

        // FOOTER
        statusLabel = new JLabel("Welcome to Student Management Portal");
        statusLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );
        statusLabel.setForeground(PURPLE);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BG);
        footer.setBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
        footer.add(statusLabel, BorderLayout.WEST);

        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setBackground(BG);
        center.add(formArea, BorderLayout.NORTH);
        center.add(tableArea, BorderLayout.CENTER);

        main.add(cards, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        // EVENTS
        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());

        clearBtn.addActionListener(e -> clearForm());

        refreshBtn.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
            clearForm();
            loadStudents();
        });

        searchBtn.addActionListener(e -> filterStudents());
        searchField.addActionListener(e -> filterStudents());

        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
            loadStudents();
        });

        exportBtn.addActionListener(e -> exportToCSV());

        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromTable();
            }
        });
    }

    // GRADIENT HEADER PANEL
    private class GradientPanel extends JPanel {

        private final Color first;
        private final Color second;

        GradientPanel(Color first, Color second) {
            this.first = first;
            this.second = second;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY
            );

            g2.setPaint(new GradientPaint(
                0, 0, first,
                getWidth(), getHeight(), second
            ));

            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    // STATISTIC CARD
    private JPanel createCard(
        String heading, JLabel value, Color color, String caption
    ) {

        JPanel card = new JPanel(new BorderLayout(5, 8));
        card.setBackground(color);
        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    color.darker(), 1
                ),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
            )
        );

        JLabel title = new JLabel(heading);
        title.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );
        title.setForeground(Color.WHITE);

        value.setFont(
            new Font("Segoe UI", Font.BOLD, 32)
        );
        value.setForeground(Color.WHITE);

        JLabel small = new JLabel(caption);
        small.setFont(
            new Font("Segoe UI", Font.PLAIN, 11)
        );
        small.setForeground(new Color(240, 240, 255));

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(value, BorderLayout.WEST);
        bottom.add(small, BorderLayout.SOUTH);

        card.add(title, BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);

        return card;
    }

    // FORM FIELD
    private void addFormField(
        JPanel panel, String label, JComponent field
    ) {

        JPanel item = new JPanel(new BorderLayout(4, 5));
        item.setBackground(Color.WHITE);

        JLabel text = new JLabel(label);
        text.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );
        text.setForeground(DARK);

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        if (field instanceof JTextField) {
            field.setBackground(new Color(250, 249, 255));
        }

        item.add(text, BorderLayout.NORTH);
        item.add(field, BorderLayout.CENTER);

        panel.add(item);
    }

    // ROUNDED BUTTON
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                Color current = getModel().isRollover()
                    ? color.brighter() : color;

                g2.setColor(current);
                g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 15, 15
                );

                g2.dispose();

                setForeground(Color.WHITE);
                super.paintComponent(g);
            }
        };

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
            BorderFactory.createEmptyBorder(12, 18, 12, 18)
        );

        return button;
    }

    // VALIDATION
    private boolean validateFields() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String department = departmentField.getText().trim();
        String ageText = ageField.getText().trim();
        String phone = phoneField.getText().trim();
        String course = courseField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty() || email.isEmpty()
            || department.isEmpty() || ageText.isEmpty()
            || phone.isEmpty() || course.isEmpty()
            || address.isEmpty()) {

            showMessage("Please fill in all student details.");
            return false;
        }

        if (!name.matches("[a-zA-Z .'-]+")) {
            showMessage("Enter a valid student name.");
            return false;
        }

        if (!email.matches(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {
            showMessage("Enter a valid email address.");
            return false;
        }

        if (!phone.matches("[0-9]{10,15}")) {
            showMessage("Enter a valid phone number.");
            return false;
        }

        if (genderBox.getSelectedIndex() == 0) {
            showMessage("Please select gender.");
            return false;
        }

        if (yearBox.getSelectedIndex() == 0) {
            showMessage("Please select year of study.");
            return false;
        }

        if (department.length() > 50
            || course.length() > 100
            || address.length() > 255) {

            showMessage("One or more fields exceed the allowed length.");
            return false;
        }

        try {

            int age = Integer.parseInt(ageText);

            if (age < 1 || age > 120) {
                showMessage("Age must be between 1 and 120.");
                return false;
            }

        } catch (NumberFormatException ex) {

            showMessage("Age must be a valid number.");
            return false;
        }

        return true;
    }

    // CREATE STUDENT
    private Student getStudentFromForm() {

        return new Student(
            nameField.getText().trim(),
            emailField.getText().trim(),
            departmentField.getText().trim(),
            Integer.parseInt(ageField.getText().trim()),
            phoneField.getText().trim(),
            genderBox.getSelectedItem().toString(),
            courseField.getText().trim(),
            Integer.parseInt(yearBox.getSelectedItem().toString()),
            addressField.getText().trim()
        );
    }

    // ADD
    private void addStudent() {

        if (!validateFields()) return;

        try {

            Student student = getStudentFromForm();

            dao.addStudent(student);

            loadStudents();
            clearForm();

            statusLabel.setText("Student added successfully.");

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // LOAD
    private void loadStudents() {

        tableModel.setRowCount(0);

        try {

            List<Student> students = dao.getAllStudents();

            Set<String> departments = new HashSet<>();
            int totalAge = 0;

            for (Student s : students) {

                tableModel.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getEmail(),
                    s.getDepartment(),
                    s.getAge(),
                    s.getPhone(),
                    s.getGender(),
                    s.getCourse(),
                    s.getYearOfStudy() == 0
                        ? "" : s.getYearOfStudy(),
                    s.getAddress()
                });

                if (s.getDepartment() != null) {
                    departments.add(
                        s.getDepartment().toLowerCase()
                    );
                }

                totalAge += s.getAge();
            }

            totalValue.setText(
                String.valueOf(students.size())
            );

            departmentValue.setText(
                String.valueOf(departments.size())
            );

            int average = students.isEmpty()
                ? 0 : totalAge / students.size();

            averageAgeValue.setText(
                String.valueOf(average)
            );

            statusLabel.setText(
                "Student records loaded successfully."
            );

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // SEARCH
    private void filterStudents() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(search)
                )
            );
        }

        statusLabel.setText("Search completed.");
    }

    // SELECT TABLE ROW
    private void fillFormFromTable() {

        int row = studentTable.getSelectedRow();

        if (row < 0) return;

        int modelRow =
            studentTable.convertRowIndexToModel(row);

        nameField.setText(getCell(modelRow, 1));
        emailField.setText(getCell(modelRow, 2));
        departmentField.setText(getCell(modelRow, 3));
        ageField.setText(getCell(modelRow, 4));
        phoneField.setText(getCell(modelRow, 5));

        String gender = getCell(modelRow, 6);
        genderBox.setSelectedItem(
            gender.isEmpty() ? "Select Gender" : gender
        );

        courseField.setText(getCell(modelRow, 7));

        String year = getCell(modelRow, 8);
        yearBox.setSelectedItem(
            year.isEmpty() ? "Select Year" : year
        );

        addressField.setText(getCell(modelRow, 9));
    }

    private String getCell(int row, int column) {

        Object value = tableModel.getValueAt(row, column);

        return value == null ? "" : value.toString();
    }

    // UPDATE
    private void updateStudent() {

        int row = studentTable.getSelectedRow();

        if (row < 0) {
            showMessage("Select a student to update.");
            return;
        }

        if (!validateFields()) return;

        try {

            int modelRow =
                studentTable.convertRowIndexToModel(row);

            int id = (int) tableModel.getValueAt(modelRow, 0);

            Student student = getStudentFromForm();
            student.setId(id);

            dao.updateStudent(student);

            loadStudents();
            clearForm();

            statusLabel.setText("Student update request completed.");

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // DELETE
    private void deleteStudent() {

        int row = studentTable.getSelectedRow();

        if (row < 0) {
            showMessage("Select a student to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this student?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            try {

                int modelRow =
                    studentTable.convertRowIndexToModel(row);

                int id = (int) tableModel.getValueAt(modelRow, 0);

                dao.deleteStudent(id);

                loadStudents();
                clearForm();

                statusLabel.setText("Student delete request completed.");

            } catch (Exception ex) {
                showError(ex);
            }
        }
    }

    // CLEAR
    private void clearForm() {

        nameField.setText("");
        emailField.setText("");
        departmentField.setText("");
        ageField.setText("");
        phoneField.setText("");
        courseField.setText("");
        addressField.setText("");

        genderBox.setSelectedIndex(0);
        yearBox.setSelectedIndex(0);

        studentTable.clearSelection();

        statusLabel.setText("Form cleared.");
    }

    // EXPORT CSV
    private void exportToCSV() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Export Student Records");
        chooser.setSelectedFile(
            new File("StudentRecords.csv")
        );

        int result = chooser.showSaveDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getAbsolutePath() + ".csv");
        }

        if (file.exists()) {

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "File already exists. Replace it?",
                "Confirm Export",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) return;
        }

        try {

            List<Student> students = dao.getAllStudents();

            try (FileWriter writer = new FileWriter(file)) {

                writer.write(
                    "ID,Name,Email,Department,Age,Phone,"
                    + "Gender,Course,Year,Address\n"
                );

                for (Student s : students) {

                    Object[] values = {
                        s.getId(),
                        s.getName(),
                        s.getEmail(),
                        s.getDepartment(),
                        s.getAge(),
                        s.getPhone(),
                        s.getGender(),
                        s.getCourse(),
                        s.getYearOfStudy() == 0
                            ? "" : s.getYearOfStudy(),
                        s.getAddress()
                    };

                    for (int i = 0; i < values.length; i++) {

                        String value = values[i] == null
                            ? "" : values[i].toString();

                        value = "\"" +
                            value.replace("\"", "\"\"") +
                            "\"";

                        writer.write(value);

                        if (i < values.length - 1) {
                            writer.write(",");
                        }
                    }

                    writer.write(System.lineSeparator());
                }
            }

            JOptionPane.showMessageDialog(
                this,
                students.size() + " records exported successfully!",
                "Export Complete",
                JOptionPane.INFORMATION_MESSAGE
            );

            statusLabel.setText("CSV export completed.");

        } catch (IOException ex) {

            showError(ex);

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // MESSAGE
    private void showMessage(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Student Portal",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ERROR
    private void showError(Exception ex) {

        JOptionPane.showMessageDialog(
            this,
            "Error: " + ex.getMessage(),
            "Application Error",
            JOptionPane.ERROR_MESSAGE
        );

        statusLabel.setText("An error occurred.");
    }

    // MAIN
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            new StudentManagementGUI().setVisible(true);
        });
    }
}


