import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Dashboard.java
 * Main dashboard view displaying summary statistics, quick action triggers,
 * and system welcome message.
 */
public class Dashboard extends JPanel {
    private final StudentManager studentManager;
    private final Main mainFrame;

    private JLabel totalStudentsLabel;
    private JLabel compCountLabel;
    private JLabel itCountLabel;
    private JLabel mechCountLabel;
    private JLabel civilCountLabel;
    private JLabel entcCountLabel;

    // Palette Colors
    private static final Color BG_COLOR = new Color(245, 247, 250);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color PRIMARY_BLUE = new Color(37, 99, 235);
    private static final Color PRIMARY_HOVER = new Color(29, 78, 216);
    private static final Color TEXT_DARK = new Color(15, 23, 42); // Deep high-contrast navy
    private static final Color TEXT_MUTED = new Color(71, 85, 105); // Readable slate
    private static final Color BORDER_COLOR = new Color(226, 232, 240);

    public Dashboard(StudentManager studentManager, Main mainFrame) {
        this.studentManager = studentManager;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(20, 20));
        setBackground(BG_COLOR);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        initComponents();
        refreshStatistics();
    }

    private void initComponents() {
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(BG_COLOR);

        JPanel metricsRow = new JPanel(new GridLayout(1, 3, 20, 0));
        metricsRow.setBackground(BG_COLOR);
        metricsRow.setMaximumSize(new Dimension(2000, 130));

        JPanel totalCard = createMetricCard(
                "Total Registered Students",
                "0",
                new Color(37, 99, 235),
                "Active in-memory records"
        );
        totalStudentsLabel = (JLabel) totalCard.getClientProperty("valueLabel");

        JPanel modeCard = createMetricCard(
                "System Storage Mode",
                "In-Memory",
                new Color(16, 185, 129),
                "Java Collections (ArrayList)"
        );

        JPanel statusCard = createMetricCard(
                "Validation Status",
                "Strict",
                new Color(217, 119, 6),
                "Regex & Duplicate Checks Active"
        );

        metricsRow.add(totalCard);
        metricsRow.add(modeCard);
        metricsRow.add(statusCard);

        centerPanel.add(metricsRow);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel splitPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        splitPanel.setBackground(BG_COLOR);

        splitPanel.add(createDepartmentBreakdownCard());
        splitPanel.add(createQuickActionsCard());

        centerPanel.add(splitPanel);

        JScrollPane scrollPane = new JScrollPane(centerPanel);
        scrollPane.setBorder(null);
        scrollPane.setBackground(BG_COLOR);
        scrollPane.getViewport().setBackground(BG_COLOR);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_COLOR);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(BG_COLOR);

        JLabel titleLabel = new JLabel("Student Registration System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(TEXT_DARK);

        JLabel subLabel = new JLabel("Welcome! Manage, register, and analyze student academic records effortlessly.");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(TEXT_MUTED);

        textPanel.add(titleLabel);
        textPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        textPanel.add(subLabel);

        header.add(textPanel, BorderLayout.WEST);

        JButton refreshBtn = new JButton("↻ Refresh Dashboard") {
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
        refreshBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshBtn.setForeground(PRIMARY_BLUE);
        refreshBtn.setBackground(new Color(239, 246, 255));
        refreshBtn.setFocusPainted(false);
        refreshBtn.setContentAreaFilled(false);
        refreshBtn.setOpaque(false);
        refreshBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshBtn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(PRIMARY_BLUE, 1, true),
                new EmptyBorder(8, 14, 8, 14)
        ));
        refreshBtn.addActionListener(e -> refreshStatistics());

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setBackground(BG_COLOR);
        btnWrapper.add(refreshBtn);
        header.add(btnWrapper, BorderLayout.EAST);

        return header;
    }

    private JPanel createMetricCard(String title, String value, Color accentColor, String subtitle) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, accentColor),
                BorderFactory.createCompoundBorder(
                        new LineBorder(BORDER_COLOR, 1, false),
                        new EmptyBorder(16, 20, 16, 20)
                )
        ));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLbl.setForeground(TEXT_MUTED);

        JLabel valLbl = new JLabel(value);
        valLbl.setFont(new Font("Segoe UI", Font.BOLD, 30));
        valLbl.setForeground(TEXT_DARK);

        JLabel subLbl = new JLabel(subtitle);
        subLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subLbl.setForeground(TEXT_MUTED);

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setBackground(CARD_BG);
        inner.add(titleLbl);
        inner.add(Box.createRigidArea(new Dimension(0, 8)));
        inner.add(valLbl);
        inner.add(Box.createRigidArea(new Dimension(0, 4)));
        inner.add(subLbl);

        card.add(inner, BorderLayout.CENTER);
        card.putClientProperty("valueLabel", valLbl);

        return card;
    }

    private JPanel createDepartmentBreakdownCard() {
        JPanel card = new JPanel(new BorderLayout(10, 15));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, false),
                new EmptyBorder(20, 22, 20, 22)
        ));

        JLabel titleLbl = new JLabel("Department Distribution");
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLbl.setForeground(TEXT_DARK);
        card.add(titleLbl, BorderLayout.NORTH);

        JPanel rowsPanel = new JPanel(new GridLayout(5, 1, 0, 10));
        rowsPanel.setBackground(CARD_BG);

        compCountLabel = new JLabel("0");
        itCountLabel = new JLabel("0");
        mechCountLabel = new JLabel("0");
        civilCountLabel = new JLabel("0");
        entcCountLabel = new JLabel("0");

        rowsPanel.add(createDeptRow("Computer Engineering", compCountLabel, new Color(37, 99, 235)));
        rowsPanel.add(createDeptRow("Information Technology", itCountLabel, new Color(13, 148, 136)));
        rowsPanel.add(createDeptRow("Mechanical Engineering", mechCountLabel, new Color(217, 119, 6)));
        rowsPanel.add(createDeptRow("Civil Engineering", civilCountLabel, new Color(124, 58, 237)));
        rowsPanel.add(createDeptRow("ENTC Engineering", entcCountLabel, new Color(219, 39, 119)));

        card.add(rowsPanel, BorderLayout.CENTER);
        return card;
    }

    private JPanel createDeptRow(String deptName, JLabel countLabel, Color badgeColor) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(CARD_BG);

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        left.setBackground(CARD_BG);

        JLabel dot = new JLabel("●");
        dot.setFont(new Font("SansSerif", Font.PLAIN, 14));
        dot.setForeground(badgeColor);

        JLabel nameLbl = new JLabel(deptName);
        nameLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        nameLbl.setForeground(TEXT_DARK);

        left.add(dot);
        left.add(nameLbl);

        countLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        countLabel.setForeground(badgeColor);
        countLabel.setBorder(new EmptyBorder(2, 8, 2, 8));

        row.add(left, BorderLayout.WEST);
        row.add(countLabel, BorderLayout.EAST);
        return row;
    }

    private JPanel createQuickActionsCard() {
        JPanel card = new JPanel(new BorderLayout(10, 15));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, false),
                new EmptyBorder(20, 22, 20, 22)
        ));

        JLabel titleLbl = new JLabel("Quick Actions & Navigation");
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLbl.setForeground(TEXT_DARK);
        card.add(titleLbl, BorderLayout.NORTH);

        JPanel btnList = new JPanel(new GridLayout(3, 1, 0, 12));
        btnList.setBackground(CARD_BG);

        JButton regBtn = createActionButton(
                "Register New Student",
                "Add student details, validate fields, and save to records",
                new Color(37, 99, 235),
                e -> mainFrame.showRegistration()
        );

        JButton recordsBtn = createActionButton(
                "View Student Records Table",
                "Browse student list, perform search query, or delete records",
                new Color(13, 148, 136),
                e -> mainFrame.showRecords()
        );

        JButton refreshAllBtn = createActionButton(
                "Refresh Dashboard Statistics",
                "Recalculate department counts and student statistics",
                new Color(71, 85, 105),
                e -> refreshStatistics()
        );

        btnList.add(regBtn);
        btnList.add(recordsBtn);
        btnList.add(refreshAllBtn);

        card.add(btnList, BorderLayout.CENTER);
        return card;
    }

    private JButton createActionButton(String title, String subtitle, Color baseColor, java.awt.event.ActionListener action) {
        JButton button = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setLayout(new BorderLayout(8, 2));
        button.setBackground(new Color(248, 250, 252));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, baseColor),
                BorderFactory.createCompoundBorder(
                        new LineBorder(BORDER_COLOR, 1, false),
                        new EmptyBorder(10, 14, 10, 14)
                )
        ));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLbl.setForeground(TEXT_DARK);

        JLabel subLbl = new JLabel(subtitle);
        subLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subLbl.setForeground(TEXT_MUTED);

        JPanel textWrapper = new JPanel();
        textWrapper.setLayout(new BoxLayout(textWrapper, BoxLayout.Y_AXIS));
        textWrapper.setOpaque(false);
        textWrapper.add(titleLbl);
        textWrapper.add(Box.createRigidArea(new Dimension(0, 3)));
        textWrapper.add(subLbl);

        JLabel arrowLbl = new JLabel("➔");
        arrowLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        arrowLbl.setForeground(baseColor);

        button.add(textWrapper, BorderLayout.WEST);
        button.add(arrowLbl, BorderLayout.EAST);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(239, 246, 255));
                button.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(248, 250, 252));
                button.repaint();
            }
        });

        button.addActionListener(action);
        return button;
    }

    public void refreshStatistics() {
        if (studentManager == null) return;

        int total = studentManager.getTotalCount();
        if (totalStudentsLabel != null) {
            totalStudentsLabel.setText(String.valueOf(total));
        }

        if (compCountLabel != null) {
            compCountLabel.setText(String.valueOf(studentManager.getCountByDepartment("Computer")));
        }
        if (itCountLabel != null) {
            itCountLabel.setText(String.valueOf(studentManager.getCountByDepartment("IT")));
        }
        if (mechCountLabel != null) {
            mechCountLabel.setText(String.valueOf(studentManager.getCountByDepartment("Mechanical")));
        }
        if (civilCountLabel != null) {
            civilCountLabel.setText(String.valueOf(studentManager.getCountByDepartment("Civil")));
        }
        if (entcCountLabel != null) {
            entcCountLabel.setText(String.valueOf(studentManager.getCountByDepartment("ENTC")));
        }
    }
}
