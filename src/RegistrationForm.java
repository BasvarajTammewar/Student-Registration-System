import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * RegistrationForm.java
 * Form view allowing users to register new students with extensive field validation.
 */
public class RegistrationForm extends JPanel {
    private final StudentManager studentManager;
    private final Main mainFrame;

    // Form input controls
    private JTextField rollNoField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField mobileField;
    private JRadioButton maleRadio;
    private JRadioButton femaleRadio;
    private JRadioButton otherRadio;
    private ButtonGroup genderGroup;
    private JComboBox<String> deptCombo;
    private JComboBox<String> yearCombo;
    private JTextField dobField;
    private JTextArea addressArea;

    // Palette Colors
    private static final Color BG_COLOR = new Color(245, 247, 250);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color PRIMARY_BLUE = new Color(37, 99, 235);
    private static final Color PRIMARY_HOVER = new Color(29, 78, 216);
    private static final Color TEXT_DARK = new Color(30, 41, 59);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color BORDER_COLOR = new Color(203, 213, 225);

    public RegistrationForm(StudentManager studentManager, Main mainFrame) {
        this.studentManager = studentManager;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 15));
        setBackground(BG_COLOR);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        initComponents();
    }

    private void initComponents() {
        // NORTH: Header
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // CENTER: Form Card inside scroll pane
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        centerWrapper.setBackground(BG_COLOR);

        JPanel formCard = createFormCard();
        centerWrapper.add(formCard);

        JScrollPane scrollPane = new JScrollPane(centerWrapper);
        scrollPane.setBorder(null);
        scrollPane.setBackground(BG_COLOR);
        scrollPane.getViewport().setBackground(BG_COLOR);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_COLOR);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(BG_COLOR);

        JLabel title = new JLabel("Student Registration Form");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_DARK);

        JLabel sub = new JLabel("Enter accurate student details. Fields marked with (*) are required.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(TEXT_MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 3)));
        titlePanel.add(sub);

        header.add(titlePanel, BorderLayout.WEST);

        // Back to Dashboard button
        JButton backBtn = createStyledButton("← Back to Dashboard", new Color(241, 245, 249), TEXT_DARK, e -> mainFrame.showDashboard());
        backBtn.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        JPanel rightWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightWrapper.setBackground(BG_COLOR);
        rightWrapper.add(backBtn);
        header.add(rightWrapper, BorderLayout.EAST);

        return header;
    }

    private JPanel createFormCard() {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(226, 232, 240), 1, false),
                new EmptyBorder(25, 35, 30, 35)
        ));
        card.setPreferredSize(new Dimension(780, 560));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Roll Number
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        card.add(createFieldLabel("Roll Number *"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
        rollNoField = createStyledTextField();
        card.add(rollNoField, gbc);

        // 2. Full Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        card.add(createFieldLabel("Full Name *"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.7;
        nameField = createStyledTextField();
        card.add(nameField, gbc);

        // 3. Email Address
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        card.add(createFieldLabel("Email Address *"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.7;
        emailField = createStyledTextField();
        card.add(emailField, gbc);

        // 4. Mobile Number
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.3;
        card.add(createFieldLabel("Mobile Number (10 digits) *"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.7;
        mobileField = createStyledTextField();
        card.add(mobileField, gbc);

        // 5. Gender
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.3;
        card.add(createFieldLabel("Gender *"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0.7;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        genderPanel.setBackground(CARD_BG);
        maleRadio = new JRadioButton("Male");
        maleRadio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        maleRadio.setBackground(CARD_BG);
        maleRadio.setForeground(TEXT_DARK);
        maleRadio.setFocusPainted(false);

        femaleRadio = new JRadioButton("Female");
        femaleRadio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        femaleRadio.setBackground(CARD_BG);
        femaleRadio.setForeground(TEXT_DARK);
        femaleRadio.setFocusPainted(false);

        otherRadio = new JRadioButton("Other");
        otherRadio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        otherRadio.setBackground(CARD_BG);
        otherRadio.setForeground(TEXT_DARK);
        otherRadio.setFocusPainted(false);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);

        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);
        card.add(genderPanel, gbc);

        // 6. Department
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.3;
        card.add(createFieldLabel("Department *"), gbc);
        gbc.gridx = 1; gbc.gridy = 5; gbc.weightx = 0.7;
        String[] departments = {"-- Select Department --", "Computer", "IT", "Mechanical", "Civil", "ENTC"};
        deptCombo = new JComboBox<>(departments);
        deptCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        deptCombo.setForeground(TEXT_DARK);
        deptCombo.setBackground(Color.WHITE);
        deptCombo.setPreferredSize(new Dimension(100, 34));
        card.add(deptCombo, gbc);

        // 7. Academic Year
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0.3;
        card.add(createFieldLabel("Academic Year *"), gbc);
        gbc.gridx = 1; gbc.gridy = 6; gbc.weightx = 0.7;
        String[] years = {"-- Select Academic Year --", "First Year", "Second Year", "Third Year", "Fourth Year"};
        yearCombo = new JComboBox<>(years);
        yearCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        yearCombo.setForeground(TEXT_DARK);
        yearCombo.setBackground(Color.WHITE);
        yearCombo.setPreferredSize(new Dimension(100, 34));
        card.add(yearCombo, gbc);

        // 8. Date of Birth
        gbc.gridx = 0; gbc.gridy = 7; gbc.weightx = 0.3;
        card.add(createFieldLabel("Date of Birth (YYYY-MM-DD) *"), gbc);
        gbc.gridx = 1; gbc.gridy = 7; gbc.weightx = 0.7;
        dobField = createStyledTextField();
        card.add(dobField, gbc);

        // 9. Address
        gbc.gridx = 0; gbc.gridy = 8; gbc.weightx = 0.3;
        card.add(createFieldLabel("Residential Address *"), gbc);
        gbc.gridx = 1; gbc.gridy = 8; gbc.weightx = 0.7;
        addressArea = new JTextArea(3, 20);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        addressArea.setForeground(TEXT_DARK);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setBorder(new EmptyBorder(6, 8, 6, 8));
        JScrollPane addressScroll = new JScrollPane(addressArea);
        addressScroll.setBorder(new LineBorder(BORDER_COLOR, 1));
        card.add(addressScroll, gbc);

        // BUTTONS ROW
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2; gbc.weightx = 1.0;
        gbc.insets = new Insets(20, 10, 5, 10);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        buttonPanel.setBackground(CARD_BG);

        // Reset Button
        JButton resetBtn = createStyledButton("Reset Form", new Color(241, 245, 249), TEXT_DARK, e -> resetForm());
        resetBtn.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        // Register Button (Vibrant Blue with Crisp White Text)
        JButton registerBtn = createStyledButton("Register Student", PRIMARY_BLUE, Color.WHITE, e -> handleRegistration());

        buttonPanel.add(resetBtn);
        buttonPanel.add(registerBtn);

        card.add(buttonPanel, gbc);

        return card;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(TEXT_DARK);
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(TEXT_DARK);
        field.setCaretColor(TEXT_DARK);
        field.setPreferredSize(new Dimension(100, 34));
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1),
                new EmptyBorder(4, 10, 4, 10)
        ));
        return field;
    }

    private JButton createStyledButton(String text, Color bgColor, Color fgColor, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(fgColor);
        btn.setBackground(bgColor);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (bgColor.equals(PRIMARY_BLUE)) {
                    btn.setBackground(PRIMARY_HOVER);
                } else if (bgColor.equals(new Color(241, 245, 249))) {
                    btn.setBackground(new Color(226, 232, 240));
                }
                btn.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bgColor);
                btn.repaint();
            }
        });

        btn.addActionListener(action);
        return btn;
    }

    private void handleRegistration() {
        String rollNumber = rollNoField.getText();
        String fullName = nameField.getText();
        String email = emailField.getText();
        String mobile = mobileField.getText();

        String gender = "";
        if (maleRadio.isSelected()) gender = "Male";
        else if (femaleRadio.isSelected()) gender = "Female";
        else if (otherRadio.isSelected()) gender = "Other";

        String department = (String) deptCombo.getSelectedItem();
        String academicYear = (String) yearCombo.getSelectedItem();
        String dob = dobField.getText();
        String address = addressArea.getText();

        boolean isValid = Validation.validateStudentForm(
                this,
                rollNumber,
                fullName,
                email,
                mobile,
                gender,
                department,
                academicYear,
                dob,
                address,
                studentManager
        );

        if (!isValid) return;

        Student newStudent = new Student(
                rollNumber,
                fullName,
                email,
                mobile,
                gender,
                department,
                academicYear,
                dob,
                address
        );

        boolean added = studentManager.addStudent(newStudent);
        if (added) {
            Validation.showSuccess(
                    this,
                    "Student registered successfully!\n" +
                    "Roll No: " + newStudent.getRollNumber() + "\n" +
                    "Name: " + newStudent.getFullName() + "\n" +
                    "Department: " + newStudent.getDepartment()
            );

            resetForm();
            mainFrame.notifyDataChanged();

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Would you like to view the updated Student Records table now?",
                    "View Records",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {
                mainFrame.showRecords();
            }
        } else {
            Validation.showError(this, "Failed to register student. Roll number already exists in memory.");
        }
    }

    public void resetForm() {
        rollNoField.setText("");
        nameField.setText("");
        emailField.setText("");
        mobileField.setText("");
        genderGroup.clearSelection();
        deptCombo.setSelectedIndex(0);
        yearCombo.setSelectedIndex(0);
        dobField.setText("");
        addressArea.setText("");
        rollNoField.requestFocus();
    }
}
