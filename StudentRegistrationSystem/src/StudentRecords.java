import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * StudentRecords.java
 * Records view displaying all registered students inside a styled JTable.
 * Supports search (by Roll No or Name), record deletion, refresh, and detail viewing.
 */
public class StudentRecords extends JPanel {
    private final StudentManager studentManager;
    private final Main mainFrame;

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel recordCountLabel;

    // Palette Colors
    private static final Color BG_COLOR = new Color(245, 247, 250);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color PRIMARY_BLUE = new Color(37, 99, 235);
    private static final Color PRIMARY_HOVER = new Color(29, 78, 216);
    private static final Color DANGER_RED = new Color(220, 38, 38);
    private static final Color DANGER_HOVER = new Color(185, 28, 28);
    private static final Color TEXT_DARK = new Color(30, 41, 59);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color BORDER_COLOR = new Color(226, 232, 240);
    private static final Color HEADER_BG = new Color(30, 41, 59);

    private static final String[] COLUMN_NAMES = {
            "Roll No", "Full Name", "Email Address", "Mobile",
            "Gender", "Department", "Academic Year", "Date of Birth"
    };

    public StudentRecords(StudentManager studentManager, Main mainFrame) {
        this.studentManager = studentManager;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 15));
        setBackground(BG_COLOR);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        initComponents();
        loadAllRecords();
    }

    private void initComponents() {
        // NORTH: Header + Search Toolbar
        JPanel topContainer = new JPanel();
        topContainer.setLayout(new BoxLayout(topContainer, BoxLayout.Y_AXIS));
        topContainer.setBackground(BG_COLOR);

        topContainer.add(createHeaderPanel());
        topContainer.add(Box.createRigidArea(new Dimension(0, 15)));
        topContainer.add(createToolbarPanel());

        add(topContainer, BorderLayout.NORTH);

        // CENTER: Table Card
        add(createTableCard(), BorderLayout.CENTER);

        // SOUTH: Footer Status / Action hints
        add(createFooterPanel(), BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_COLOR);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(BG_COLOR);

        JLabel title = new JLabel("Registered Student Records");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_DARK);

        JLabel sub = new JLabel("View, search, inspect, or remove student records from active memory.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(TEXT_MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 3)));
        titlePanel.add(sub);

        header.add(titlePanel, BorderLayout.WEST);

        // Register new student shortcut button
        JButton newStudentBtn = createCustomButton("+ Register New Student", PRIMARY_BLUE, Color.WHITE, e -> mainFrame.showRegistration());

        JPanel rightWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightWrapper.setBackground(BG_COLOR);
        rightWrapper.add(newStudentBtn);
        header.add(rightWrapper, BorderLayout.EAST);

        return header;
    }

    private JPanel createToolbarPanel() {
        JPanel toolbar = new JPanel(new BorderLayout(15, 0));
        toolbar.setBackground(CARD_BG);
        toolbar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, false),
                new EmptyBorder(12, 16, 12, 16)
        ));

        // LEFT: Search Input + Search Button
        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchBox.setBackground(CARD_BG);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        searchLabel.setForeground(TEXT_DARK);

        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setForeground(TEXT_DARK);
        searchField.setCaretColor(TEXT_DARK);
        searchField.setPreferredSize(new Dimension(220, 36));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1),
                new EmptyBorder(4, 10, 4, 10)
        ));
        searchField.setToolTipText("Enter Roll Number or Full Name");
        searchField.addActionListener(e -> performSearch());

        JButton searchBtn = createCustomButton("Search", PRIMARY_BLUE, Color.WHITE, e -> performSearch());

        JButton refreshBtn = createCustomButton("Reset / Refresh", new Color(241, 245, 249), TEXT_DARK, e -> {
            searchField.setText("");
            loadAllRecords();
        });
        refreshBtn.setBorder(new LineBorder(new Color(203, 213, 225), 1, true));

        searchBox.add(searchLabel);
        searchBox.add(searchField);
        searchBox.add(searchBtn);
        searchBox.add(refreshBtn);

        toolbar.add(searchBox, BorderLayout.WEST);

        // RIGHT: Action buttons (View Details & Delete)
        JPanel actionBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionBox.setBackground(CARD_BG);

        JButton viewBtn = createCustomButton("View Details", new Color(241, 245, 249), PRIMARY_BLUE, e -> showSelectedDetails());
        viewBtn.setBorder(new LineBorder(PRIMARY_BLUE, 1, true));

        JButton deleteBtn = createCustomButton("Delete Selected", DANGER_RED, Color.WHITE, e -> handleDeleteSelected());

        actionBox.add(viewBtn);
        actionBox.add(deleteBtn);

        toolbar.add(actionBox, BorderLayout.EAST);

        return toolbar;
    }

    private JPanel createTableCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_BG);
        card.setBorder(new LineBorder(BORDER_COLOR, 1, false));

        tableModel = new DefaultTableModel(COLUMN_NAMES, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_DARK);
        table.setRowHeight(34);
        table.setShowGrid(true);
        table.setGridColor(new Color(226, 232, 240));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(219, 234, 254)); // Soft sky blue selection
        table.setSelectionForeground(new Color(15, 23, 42));   // Dark navy text when selected
        table.setFillsViewportHeight(true);

        // Header Styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(HEADER_BG);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 38));
        header.setReorderingAllowed(false);

        // Alternating row color renderer
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(248, 250, 252));
                    }
                    c.setForeground(TEXT_DARK);
                } else {
                    c.setBackground(new Color(219, 234, 254));
                    c.setForeground(new Color(15, 23, 42));
                }
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return c;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        table.getColumnModel().getColumn(0).setPreferredWidth(85);   // Roll No
        table.getColumnModel().getColumn(1).setPreferredWidth(140);  // Name
        table.getColumnModel().getColumn(2).setPreferredWidth(180);  // Email
        table.getColumnModel().getColumn(3).setPreferredWidth(100);  // Mobile
        table.getColumnModel().getColumn(4).setPreferredWidth(75);   // Gender
        table.getColumnModel().getColumn(5).setPreferredWidth(110);  // Dept
        table.getColumnModel().getColumn(6).setPreferredWidth(100);  // Year
        table.getColumnModel().getColumn(7).setPreferredWidth(95);   // DOB

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showSelectedDetails();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Color.WHITE);
        card.add(scrollPane, BorderLayout.CENTER);
        return card;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BG_COLOR);

        recordCountLabel = new JLabel("Total Records: 0");
        recordCountLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        recordCountLabel.setForeground(TEXT_DARK);

        JLabel tipLabel = new JLabel("Tip: Double-click any row to inspect complete student profile and address.");
        tipLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        tipLabel.setForeground(TEXT_MUTED);

        footer.add(recordCountLabel, BorderLayout.WEST);
        footer.add(tipLabel, BorderLayout.EAST);
        return footer;
    }

    private JButton createCustomButton(String text, Color bgColor, Color fgColor, java.awt.event.ActionListener action) {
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
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(fgColor);
        btn.setBackground(bgColor);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (bgColor.equals(PRIMARY_BLUE)) {
                    btn.setBackground(PRIMARY_HOVER);
                } else if (bgColor.equals(DANGER_RED)) {
                    btn.setBackground(DANGER_HOVER);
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

    public void loadAllRecords() {
        populateTable(studentManager.getAllStudents());
    }

    private void performSearch() {
        String query = searchField.getText();
        ArrayList<Student> results = studentManager.searchStudents(query);
        populateTable(results);

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No student records found matching query: \"" + query + "\"",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void populateTable(ArrayList<Student> students) {
        tableModel.setRowCount(0);
        if (students != null) {
            for (Student s : students) {
                Object[] row = {
                        s.getRollNumber(),
                        s.getFullName(),
                        s.getEmail(),
                        s.getMobile(),
                        s.getGender(),
                        s.getDepartment(),
                        s.getAcademicYear(),
                        s.getDob()
                };
                tableModel.addRow(row);
            }
            recordCountLabel.setText("Total Records: " + students.size());
        } else {
            recordCountLabel.setText("Total Records: 0");
        }
    }

    private void handleDeleteSelected() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student row from the table to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String rollNo = (String) tableModel.getValueAt(selectedRow, 0);
        String name = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student record?\n\n" +
                "Roll Number: " + rollNo + "\n" +
                "Full Name:   " + name + "\n\n" +
                "This action will remove the record from in-memory storage.",
                "Confirm Student Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = studentManager.deleteStudent(rollNo);
            if (deleted) {
                JOptionPane.showMessageDialog(
                        this,
                        "Student record (" + rollNo + " - " + name + ") has been deleted successfully.",
                        "Record Deleted",
                        JOptionPane.INFORMATION_MESSAGE
                );

                if (!searchField.getText().trim().isEmpty()) {
                    performSearch();
                } else {
                    loadAllRecords();
                }
                mainFrame.notifyDataChanged();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Could not delete student. Record not found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void showSelectedDetails() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student record to view full details.",
                    "No Selection",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        String rollNo = (String) tableModel.getValueAt(selectedRow, 0);
        Student target = null;
        for (Student s : studentManager.getAllStudents()) {
            if (s.getRollNumber().equalsIgnoreCase(rollNo)) {
                target = s;
                break;
            }
        }

        if (target != null) {
            String details = "========================================\n" +
                             "        STUDENT DETAILED PROFILE        \n" +
                             "========================================\n\n" +
                             "Roll Number:    " + target.getRollNumber() + "\n" +
                             "Full Name:      " + target.getFullName() + "\n" +
                             "Email:          " + target.getEmail() + "\n" +
                             "Mobile:         " + target.getMobile() + "\n" +
                             "Gender:         " + target.getGender() + "\n" +
                             "Department:     " + target.getDepartment() + "\n" +
                             "Academic Year:  " + target.getAcademicYear() + "\n" +
                             "Date of Birth:  " + target.getDob() + "\n" +
                             "Address:        " + target.getAddress() + "\n\n" +
                             "========================================";

            JTextArea textArea = new JTextArea(details);
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
            textArea.setBackground(new Color(248, 250, 252));
            textArea.setBorder(new EmptyBorder(10, 10, 10, 10));

            JOptionPane.showMessageDialog(
                    this,
                    new JScrollPane(textArea),
                    "Student Details - " + target.getRollNumber(),
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
