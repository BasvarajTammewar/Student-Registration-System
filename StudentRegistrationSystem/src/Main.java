import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Main.java
 * Application entry point and top-level coordinator.
 * Houses the primary JFrame, dark navy sidebar navigation, and CardLayout container.
 */
public class Main extends JFrame {

    // Card identifiers
    public static final String CARD_DASHBOARD = "DASHBOARD";
    public static final String CARD_REGISTRATION = "REGISTRATION";
    public static final String CARD_RECORDS = "RECORDS";

    private final StudentManager studentManager;

    // View panels
    private CardLayout cardLayout;
    private JPanel cardsPanel;
    private Dashboard dashboardPanel;
    private RegistrationForm registrationPanel;
    private StudentRecords recordsPanel;

    // Sidebar navigation buttons
    private NavButton navDashboardBtn;
    private NavButton navRegisterBtn;
    private NavButton navRecordsBtn;
    private NavButton navExitBtn;

    // Palette Colors
    private static final Color SIDEBAR_BG = new Color(15, 23, 42); // Deep rich navy
    private static final Color SIDEBAR_MUTED = new Color(148, 163, 184);

    public Main() {
        super("Student Registration System - Desktop Application");

        // Initialize business logic layer
        this.studentManager = new StudentManager();

        initComponents();

        // Default window settings
        setSize(1120, 740);
        setMinimumSize(new Dimension(980, 640));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Confirmation on window close
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                confirmAndExit();
            }
        });
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // 1. WEST: Dark Navy Sidebar
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // 2. CENTER: CardLayout Content Area
        cardLayout = new CardLayout();
        cardsPanel = new JPanel(cardLayout);

        // Instantiate view components
        dashboardPanel = new Dashboard(studentManager, this);
        registrationPanel = new RegistrationForm(studentManager, this);
        recordsPanel = new StudentRecords(studentManager, this);

        cardsPanel.add(dashboardPanel, CARD_DASHBOARD);
        cardsPanel.add(registrationPanel, CARD_REGISTRATION);
        cardsPanel.add(recordsPanel, CARD_RECORDS);

        add(cardsPanel, BorderLayout.CENTER);

        // Set initial view
        showDashboard();
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(240, 0));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        // TOP: Branding
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        // Logo Monogram Badge
        JLabel badge = new JLabel(" SRS ");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 15));
        badge.setForeground(Color.WHITE);
        badge.setOpaque(true);
        badge.setBackground(new Color(37, 99, 235));
        badge.setBorder(new EmptyBorder(5, 12, 5, 12));
        badge.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel appTitle = new JLabel("Student Portal");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 19));
        appTitle.setForeground(Color.WHITE);
        appTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel appSub = new JLabel("College Practical Edition");
        appSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        appSub.setForeground(SIDEBAR_MUTED);
        appSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        topPanel.add(badge);
        topPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        topPanel.add(appTitle);
        topPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        topPanel.add(appSub);
        topPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Separator
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(51, 65, 85));
        sep.setBackground(new Color(51, 65, 85));
        sep.setMaximumSize(new Dimension(210, 1));
        topPanel.add(sep);
        topPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        sidebar.add(topPanel, BorderLayout.NORTH);

        // CENTER: Navigation Menu Buttons
        JPanel navMenu = new JPanel();
        navMenu.setLayout(new BoxLayout(navMenu, BoxLayout.Y_AXIS));
        navMenu.setOpaque(false);

        navDashboardBtn = new NavButton("  Dashboard", e -> showDashboard());
        navRegisterBtn = new NavButton("  Register Student", e -> showRegistration());
        navRecordsBtn = new NavButton("  Student Records", e -> showRecords());
        navExitBtn = new NavButton("  Exit System", e -> confirmAndExit());

        navMenu.add(navDashboardBtn);
        navMenu.add(Box.createRigidArea(new Dimension(0, 12)));
        navMenu.add(navRegisterBtn);
        navMenu.add(Box.createRigidArea(new Dimension(0, 12)));
        navMenu.add(navRecordsBtn);
        navMenu.add(Box.createRigidArea(new Dimension(0, 12)));
        navMenu.add(navExitBtn);

        sidebar.add(navMenu, BorderLayout.CENTER);

        // SOUTH: System Status Footer
        JPanel footer = new JPanel();
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setOpaque(false);

        JLabel statusTitle = new JLabel("• System Online");
        statusTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusTitle.setForeground(new Color(74, 222, 128)); // Bright Green
        statusTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel storageInfo = new JLabel("In-Memory Storage (ArrayList)");
        storageInfo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        storageInfo.setForeground(SIDEBAR_MUTED);
        storageInfo.setAlignmentX(Component.CENTER_ALIGNMENT);

        footer.add(statusTitle);
        footer.add(Box.createRigidArea(new Dimension(0, 4)));
        footer.add(storageInfo);

        sidebar.add(footer, BorderLayout.SOUTH);

        return sidebar;
    }

    private void updateNavSelection(NavButton activeBtn) {
        NavButton[] buttons = {navDashboardBtn, navRegisterBtn, navRecordsBtn, navExitBtn};
        for (NavButton b : buttons) {
            if (b == null) continue;
            b.setActive(b == activeBtn);
        }
    }

    /**
     * Shows the Dashboard panel.
     */
    public void showDashboard() {
        dashboardPanel.refreshStatistics();
        cardLayout.show(cardsPanel, CARD_DASHBOARD);
        updateNavSelection(navDashboardBtn);
    }

    /**
     * Shows the Student Registration form panel.
     */
    public void showRegistration() {
        cardLayout.show(cardsPanel, CARD_REGISTRATION);
        updateNavSelection(navRegisterBtn);
    }

    /**
     * Shows the Student Records table panel.
     */
    public void showRecords() {
        recordsPanel.loadAllRecords();
        cardLayout.show(cardsPanel, CARD_RECORDS);
        updateNavSelection(navRecordsBtn);
    }

    /**
     * Notifies all views when student data is added, modified, or deleted.
     */
    public void notifyDataChanged() {
        if (dashboardPanel != null) {
            dashboardPanel.refreshStatistics();
        }
        if (recordsPanel != null) {
            recordsPanel.loadAllRecords();
        }
    }

    /**
     * Confirms and closes the application safely.
     */
    public void confirmAndExit() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit the Student Registration System?\n" +
                "Note: In-memory data will be reset upon closing.",
                "Exit System",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    /**
     * Custom NavButton with explicit high-contrast graphics painting.
     * Prevents Windows Look and Feel from overriding button background with white/gray.
     */
    static class NavButton extends JButton {
        private boolean active = false;
        private boolean hovered = false;

        public NavButton(String text, java.awt.event.ActionListener action) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 13));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(new EmptyBorder(10, 16, 10, 16));
            setMaximumSize(new Dimension(210, 44));
            setPreferredSize(new Dimension(210, 44));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });

            addActionListener(action);
        }

        public void setActive(boolean active) {
            this.active = active;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            if (active) {
                // Vibrant Active Blue with crisp white text
                g2.setColor(new Color(37, 99, 235));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                setForeground(Color.WHITE);
            } else if (hovered) {
                // Lighter Slate Navy on Hover with bright text
                g2.setColor(new Color(30, 41, 68));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                setForeground(Color.WHITE);
            } else {
                // Subtle dark item background with clear readable text
                g2.setColor(new Color(24, 34, 58));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                setForeground(new Color(241, 245, 249)); // Clean bright text
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Main entry point of the desktop application.
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.setVisible(true);
        });
    }
}
