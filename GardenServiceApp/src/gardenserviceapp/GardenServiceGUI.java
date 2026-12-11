package gardenserviceapp;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Swing GUI for capturing garden service sales, calculating totals, and logging to data.txt.
 */
public class GardenServiceGUI extends JFrame {

    private JTextField txtCustomerName;
    private JTextField txtPrice;
    private JRadioButton rbLeafClearance;
    private JRadioButton rbLawnMowing;
    private JRadioButton rbHedgeCutting;
    private ButtonGroup serviceGroup;

    public GardenServiceGUI() {
        setTitle("Garden Service");
        setSize(430, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initMenuBar();
        initForm();
    }

    private void initMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File menu with Exit action
        JMenu menuFile = new JMenu("File");
        JMenuItem itemExit = new JMenuItem("Exit");
        itemExit.addActionListener(e -> System.exit(0));
        menuFile.add(itemExit);

        // Tools menu with Process and Clear actions
        JMenu menuTools = new JMenu("Tools");
        JMenuItem itemProcess = new JMenuItem("Process");
        itemProcess.addActionListener(e -> processService());

        JMenuItem itemClear = new JMenuItem("Clear");
        itemClear.addActionListener(e -> clearFields());

        menuTools.add(itemProcess);
        menuTools.add(itemClear);

        menuBar.add(menuFile);
        menuBar.add(menuTools);
        setJMenuBar(menuBar);
    }

    private void initForm() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Customer Name row
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Customer Name:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtCustomerName = new JTextField(20);
        formPanel.add(txtCustomerName, gbc);

        // Garden Services radio buttons row
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(new JLabel("Garden Services:"), gbc);

        rbLeafClearance = new JRadioButton("Leaf Clearance");
        rbLawnMowing = new JRadioButton("Lawn Mowing");
        rbHedgeCutting = new JRadioButton("Hedge Cutting");

        serviceGroup = new ButtonGroup();
        serviceGroup.add(rbLeafClearance);
        serviceGroup.add(rbLawnMowing);
        serviceGroup.add(rbHedgeCutting);

        JPanel radioPanel = new JPanel(new GridLayout(3, 1, 2, 2));
        radioPanel.add(rbLeafClearance);
        radioPanel.add(rbLawnMowing);
        radioPanel.add(rbHedgeCutting);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(radioPanel, gbc);

        // Price row
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Price:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtPrice = new JTextField(20);
        formPanel.add(txtPrice, gbc);

        // Process button row
        JButton btnProcess = new JButton("PROCESS");
        btnProcess.addActionListener(e -> processService());

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        formPanel.add(btnProcess, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    private String getSelectedService() {
        if (rbLeafClearance.isSelected()) {
            return "Leaf Clearance";
        }
        if (rbLawnMowing.isSelected()) {
            return "Lawn Mowing";
        }
        if (rbHedgeCutting.isSelected()) {
            return "Hedge Cutting";
        }
        return null;
    }

    private void processService() {
        String customerName = txtCustomerName.getText().trim();
        String selectedService = getSelectedService();
        String priceText = txtPrice.getText().trim();

        if (customerName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a customer name.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (selectedService == null) {
            JOptionPane.showMessageDialog(this, "Please select a garden service.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
            if (price < 0) {
                JOptionPane.showMessageDialog(this, "Price cannot be negative.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric price.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Compute VAT, discount, and total using Calculation
        ICalculation calc = new Calculation(price);
        double vat = calc.GetVat();
        double discount = calc.GetDiscount();
        double total = calc.GetTotal();

        String summary = "Customer Name: " + customerName + "\n"
                + "GARDEN SERVICE: " + selectedService + "\n"
                + "VAT: R " + vat + "\n"
                + "DISCOUNT: R " + discount + "\n"
                + "TOTAL: R " + total;

        JOptionPane.showMessageDialog(this, summary, "Message", JOptionPane.INFORMATION_MESSAGE);
        appendToLog(summary);
    }

    private void appendToLog(String summary) {
        try (PrintWriter out = new PrintWriter(new FileWriter("data.txt", true))) {
            out.println("DATA LOG");
            out.println("**************************************************");
            out.println(summary);
            out.println("**************************************************");
            out.println();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing to data.txt: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtCustomerName.setText("");
        txtPrice.setText("");
        serviceGroup.clearSelection();
        txtCustomerName.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GardenServiceGUI().setVisible(true));
    }
}