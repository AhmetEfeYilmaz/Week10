package workshopregistrationform;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class WorkshopRegistrationForm extends JFrame {

    private JTextField nameField;
    private JComboBox<String> workshopCombo;
    private JRadioButton morningRadio;
    private JRadioButton afternoonRadio;
    private ButtonGroup sessionGroup;
    private JCheckBox materialsCheckBox;
    private JLabel totalFeeValueLabel;
    private JLabel warningLabel;
    private JTextArea summaryArea;

    public WorkshopRegistrationForm() {
        setTitle("Workshop Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 340);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Başlık
        JLabel titleLabel = new JLabel("Workshop registration");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Orta kısım: 3 sütunlu yapı (Sol: Ad/Workshop, Orta: Session/Kit/Fee, Sağ: Summary)
        JPanel contentPanel = new JPanel(new GridLayout(1, 3, 20, 0));

        // --- SOL SÜTUN ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Participant name");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel workshopLabel = new JLabel("Workshop");
        workshopLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        workshopLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] workshops = {
            "Robotics - 150 TL",
            "Design - 100 TL",
            "Coding - 120 TL"
        };
        workshopCombo = new JComboBox<>(workshops);
        workshopCombo.setSelectedIndex(-1); // Başlangıçta seçim yok
        workshopCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        workshopCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(nameLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(nameField);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(workshopLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(workshopCombo);

        // --- ORTA SÜTUN ---
        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.Y_AXIS));

        JLabel sessionLabel = new JLabel("Session");
        sessionLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        sessionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radioPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        morningRadio = new JRadioButton("Morning");
        afternoonRadio = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);
        radioPanel.add(morningRadio);
        radioPanel.add(Box.createHorizontalStrut(10));
        radioPanel.add(afternoonRadio);

        JLabel materialsLabel = new JLabel("Optional materials");
        materialsLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        materialsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        materialsCheckBox = new JCheckBox("Materials kit (+30 TL)");
        materialsCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel feePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        feePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel feeTextLabel = new JLabel("Total fee:  ");
        feeTextLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        totalFeeValueLabel = new JLabel("0 TL");
        totalFeeValueLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        feePanel.add(feeTextLabel);
        feePanel.add(totalFeeValueLabel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton confirmButton = new JButton("Confirm");
        JButton clearButton = new JButton("Clear");
        buttonPanel.add(confirmButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(clearButton);

        middlePanel.add(sessionLabel);
        middlePanel.add(Box.createVerticalStrut(5));
        middlePanel.add(radioPanel);
        middlePanel.add(Box.createVerticalStrut(15));
        middlePanel.add(materialsLabel);
        middlePanel.add(Box.createVerticalStrut(5));
        middlePanel.add(materialsCheckBox);
        middlePanel.add(Box.createVerticalStrut(15));
        middlePanel.add(feePanel);
        middlePanel.add(Box.createVerticalStrut(15));
        middlePanel.add(buttonPanel);

        // --- SAĞ SÜTUN ---
        JPanel rightPanel = new JPanel(new BorderLayout(0, 5));
        JLabel summaryLabel = new JLabel("Registration summary");
        summaryLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                new EmptyBorder(8, 8, 8, 8)
        ));

        rightPanel.add(summaryLabel, BorderLayout.NORTH);
        rightPanel.add(summaryArea, BorderLayout.CENTER);

        contentPanel.add(leftPanel);
        contentPanel.add(middlePanel);
        contentPanel.add(rightPanel);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Alt kısım: Uyarı etiketi
        warningLabel = new JLabel(" ");
        warningLabel.setForeground(Color.RED);
        warningLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        mainPanel.add(warningLabel, BorderLayout.SOUTH);

        add(mainPanel);

        // --- OLAY DİNLEYİCİLERİ (LISTENERS) ---
        workshopCombo.addActionListener(e -> updateFee());
        materialsCheckBox.addActionListener(e -> updateFee());
        confirmButton.addActionListener(e -> handleConfirm());
        clearButton.addActionListener(e -> handleClear());
    }

    private int calculateFee() {
        int selectedIndex = workshopCombo.getSelectedIndex();
        if (selectedIndex == -1) {
            return 0; // Workshop seçilmeden ücret 0 TL kalır
        }

        int fee = 0;
        if (selectedIndex == 0) {
            fee = 150; // Robotics
        } else if (selectedIndex == 1) {
            fee = 100; // Design
        } else if (selectedIndex == 2) {
            fee = 120; // Coding
        }

        if (materialsCheckBox.isSelected()) {
            fee += 30;
        }
        return fee;
    }

    private void updateFee() {
        totalFeeValueLabel.setText(calculateFee() + " TL");
    }

    private void handleConfirm() {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            warningLabel.setText("Enter a participant name.");
            return;
        }
        if (workshopCombo.getSelectedIndex() == -1) {
            warningLabel.setText("Select a workshop.");
            return;
        }
        if (!morningRadio.isSelected() && !afternoonRadio.isSelected()) {
            warningLabel.setText("Select a session.");
            return;
        }

        // Geçerli kayıt: uyarıyı temizle ve özeti yazdır
        warningLabel.setText(" ");

        String selectedWorkshopItem = (String) workshopCombo.getSelectedItem();
        String workshopName = selectedWorkshopItem.split(" - ")[0];
        String session = morningRadio.isSelected() ? "Morning" : "Afternoon";
        String kitChoice = materialsCheckBox.isSelected() ? "Yes" : "No";
        int totalFee = calculateFee();

        String summary = "Name: " + name + "\n"
                + "Workshop: " + workshopName + "\n"
                + "Session: " + session + "\n"
                + "Materials kit: " + kitChoice + "\n"
                + "Total fee: " + totalFee + " TL";

        summaryArea.setText(summary);
    }

    private void handleClear() {
        nameField.setText("");
        workshopCombo.setSelectedIndex(-1);
        sessionGroup.clearSelection();
        materialsCheckBox.setSelected(false);
        warningLabel.setText(" ");
        summaryArea.setText("");
        updateFee();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new WorkshopRegistrationForm().setVisible(true);
        });
    }
}