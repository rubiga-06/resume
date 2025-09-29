import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class HomePage extends JFrame {
    private static final Color PRIMARY_COLOR = new Color(64, 81, 181);
    private static final Color SECONDARY_COLOR = new Color(92, 107, 192);
    private static final Color ACCENT_COLOR = new Color(255, 193, 7);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_DARK = new Color(33, 37, 41);
    private static final Color TEXT_LIGHT = new Color(108, 117, 125);

    public HomePage() {
        initializeFrame();
        setupComponents();
    }

    private void initializeFrame() {
        setTitle("Portfolio Builder - Create Your Professional Portfolio");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setBackground(BACKGROUND_COLOR);
    }

    private void setupComponents() {
        setLayout(new BorderLayout());
        
        // Add components
        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
        
        setVisible(true);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setPreferredSize(new Dimension(0, 100));
        
        // Add subtle gradient effect with layered panels
        JPanel gradientOverlay = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(0, 0, PRIMARY_COLOR, getWidth(), 0, SECONDARY_COLOR);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientOverlay.setLayout(new BorderLayout());
        
        // Title with icon
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setOpaque(false);
        
        JLabel icon = new JLabel("🚀");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        
        JLabel title = new JLabel("Portfolio Builder");
        title.setFont(new Font("Segoe UI", Font.BOLD, 42));
        title.setForeground(Color.WHITE);
        
        JLabel subtitle = new JLabel("Build Your Professional Story");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(new Color(255, 255, 255, 180));
        
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);
        
        titlePanel.add(Box.createHorizontalStrut(20));
        titlePanel.add(icon);
        titlePanel.add(Box.createHorizontalStrut(15));
        titlePanel.add(textPanel);
        
        gradientOverlay.add(titlePanel, BorderLayout.WEST);
        header.add(gradientOverlay);
        
        return header;
    }

    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        // Welcome section
        JPanel welcomeSection = createWelcomeSection();
        
        // Action buttons
        JPanel actionSection = createActionSection();
        
        // Features section
        JPanel featuresSection = createFeaturesSection();
        
        // Combine sections
        JPanel contentWrapper = new JPanel();
        contentWrapper.setLayout(new BoxLayout(contentWrapper, BoxLayout.Y_AXIS));
        contentWrapper.setBackground(BACKGROUND_COLOR);
        contentWrapper.add(Box.createVerticalStrut(40));
        contentWrapper.add(welcomeSection);
        contentWrapper.add(Box.createVerticalStrut(50));
        contentWrapper.add(actionSection);
        contentWrapper.add(Box.createVerticalStrut(50));
        contentWrapper.add(featuresSection);
        contentWrapper.add(Box.createVerticalStrut(40));
        
        mainPanel.add(contentWrapper, BorderLayout.CENTER);
        
        return mainPanel;
    }

    private JPanel createWelcomeSection() {
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(BACKGROUND_COLOR);
        welcomePanel.setMaximumSize(new Dimension(800, Integer.MAX_VALUE));
        
        JLabel welcomeTitle = new JLabel("Welcome to Your Career Journey");
        welcomeTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeTitle.setForeground(TEXT_DARK);
        welcomeTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel welcomeText = new JLabel("<html><div style='text-align: center; width: 600px;'>" +
            "Create a professional portfolio that showcases your skills, experience, and achievements. " +
            "Our intuitive platform helps you build a compelling narrative that stands out to employers." +
            "</div></html>");
        welcomeText.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeText.setForeground(TEXT_LIGHT);
        welcomeText.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        welcomePanel.add(welcomeTitle);
        welcomePanel.add(Box.createVerticalStrut(15));
        welcomePanel.add(welcomeText);
        
        // Center the welcome panel
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setBackground(BACKGROUND_COLOR);
        wrapper.add(welcomePanel);
        
        return wrapper;
    }

    private JPanel createActionSection() {
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 0));
        actionPanel.setBackground(BACKGROUND_COLOR);
        
        // Create action cards instead of simple buttons
        JPanel loginCard = createActionCard("🔐", "Login", "Access your existing portfolio", PRIMARY_COLOR);
        JPanel detailsCard = createActionCard("📝", "Personal Details", "Fill in your information", SECONDARY_COLOR);
        JPanel resumeCard = createActionCard("📄", "Generate Resume", "Create your professional resume", ACCENT_COLOR);
        
        actionPanel.add(loginCard);
        actionPanel.add(detailsCard);
        actionPanel.add(resumeCard);
        
        return actionPanel;
    }

    private JPanel createActionCard(String icon, String title, String description, Color accentColor) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_COLOR);
        card.setPreferredSize(new Dimension(280, 200));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 20), 1),
            BorderFactory.createEmptyBorder(30, 20, 30, 20)
        ));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        addHoverEffect(card, CARD_COLOR, new Color(250, 250, 250));
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel descLabel = new JLabel("<html><div style='text-align: center; width: 200px;'>" + description + "</div></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(TEXT_LIGHT);
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Accent line
        JPanel accentLine = new JPanel();
        accentLine.setBackground(accentColor);
        accentLine.setPreferredSize(new Dimension(60, 4));
        accentLine.setMaximumSize(new Dimension(60, 4));
        accentLine.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        card.add(iconLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(descLabel);
        card.add(Box.createVerticalGlue());
        card.add(accentLine);
        
        return card;
    }

    private JPanel createFeaturesSection() {
        JPanel featuresPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        featuresPanel.setBackground(BACKGROUND_COLOR);
        
        JLabel featuresTitle = new JLabel("Why Choose Portfolio Builder?");
        featuresTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        featuresTitle.setForeground(TEXT_DARK);
        
        JPanel titleWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titleWrapper.setBackground(BACKGROUND_COLOR);
        titleWrapper.add(featuresTitle);
        
        String[][] features = {
            {"⚡", "Fast & Easy", "Create your portfolio in minutes"},
            {"🎨", "Professional Design", "Beautiful, modern templates"},
            {"📱", "Responsive", "Looks great on all devices"},
            {"🔒", "Secure", "Your data is safe with us"}
        };
        
        JPanel featuresList = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        featuresList.setBackground(BACKGROUND_COLOR);
        
        for (String[] feature : features) {
            JPanel featureCard = createFeatureCard(feature[0], feature[1], feature[2]);
            featuresList.add(featureCard);
        }
        
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBackground(BACKGROUND_COLOR);
        wrapper.add(titleWrapper);
        wrapper.add(Box.createVerticalStrut(30));
        wrapper.add(featuresList);
        
        return wrapper;
    }

    private JPanel createFeatureCard(String icon, String title, String description) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_COLOR);
        card.setPreferredSize(new Dimension(200, 140));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 10), 1),
            BorderFactory.createEmptyBorder(20, 15, 20, 15)
        ));
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel descLabel = new JLabel("<html><div style='text-align: center; width: 160px;'>" + description + "</div></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(TEXT_LIGHT);
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        card.add(iconLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(descLabel);
        
        return card;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(52, 58, 64));
        footer.setPreferredSize(new Dimension(0, 60));
        
        JLabel footerText = new JLabel("© 2025 Portfolio Builder - Empowering Your Professional Journey");
        footerText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        footerText.setForeground(new Color(255, 255, 255, 180));
        footerText.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        
        footer.add(footerText, BorderLayout.WEST);
        
        return footer;
    }

    private void addHoverEffect(JPanel panel, Color normalColor, Color hoverColor) {
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                panel.setBackground(hoverColor);
                panel.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                panel.setBackground(normalColor);
                panel.repaint();
            }
        });
    }

    public static void main(String[] args) {
        // Set system look and feel for better integration
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fall back to default look and feel
        }
        
        SwingUtilities.invokeLater(() -> new HomePage());
    }
}
