import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple graphical user interface for a food ordering application.
 * This class sets up the main window, menu items, order summary, and control buttons.
 */
public class MENU extends JFrame {

    // --- UI Components ---
    private JPanel menuPanel;
    private JTextArea orderSummaryArea;
    private JLabel subtotalLabel;
    private JLabel taxLabel;
    private JLabel totalLabel;

    // --- Data & State ---
    private Map<String, Double> menuItems;
    private Map<String, Integer> currentOrder;
    private final double TAX_RATE = 0.08; // 8% sales tax
    private static final DecimalFormat df = new DecimalFormat("0.00");

    /**
     * Constructor to set up the main application window.
     */
    public MENU() {
        // --- Initialize Data ---
        currentOrder = new HashMap<>();
        initializeMenuItems();

        // --- Frame Setup ---
        setTitle("Quick Eats - Ordering System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Main layout with spacing

        // --- Create Main Panels ---
        JPanel centerPanel = createCenterPanel(); // Menu items will be here
        JPanel eastPanel = createEastPanel();     // Order summary will be here

        // --- Add Panels to Frame ---
        add(centerPanel, BorderLayout.CENTER);
        add(eastPanel, BorderLayout.EAST);

        // Center the window on the screen
        setLocationRelativeTo(null);
    }

    /**
     * Initializes the menu with item names and prices.
     */
    private void initializeMenuItems() {
        menuItems = new HashMap<>();
        menuItems.put("Malik's Hyped mangos", 120.00);
        menuItems.put("Aaron's Mango Shake", 120.00);
        menuItems.put("Benjamin's Mango Supreme", 120.00);
        menuItems.put("Mig's Ice Cream", 38.00);
        menuItems.put("tatay digong's mango juice", 80.00);
        menuItems.put("marlboro's mango Float", 100.00);
    }

    /**
     * Creates the central panel that displays the menu items.
     * @return The configured JPanel for the menu.
     */
    private JPanel createCenterPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- Header ---
        JLabel headerLabel = new JLabel("Menu", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        // --- Menu Grid ---
        menuPanel = new JPanel(new GridLayout(0, 2, 10, 10)); // 2 columns, variable rows
        for (String itemName : menuItems.keySet()) {
            menuPanel.add(createMenuItemPanel(itemName, menuItems.get(itemName)));
        }

        // --- Scroll Pane for Menu ---
        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // Remove default border
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        return mainPanel;
    }

    /**
     * Creates a single panel for a menu item with its name, price, and an add button.
     * @param name The name of the food item.
     * @param price The price of the food item.
     * @return A styled JPanel for one menu item.
     */
    private JPanel createMenuItemPanel(String name, double price) {
        JPanel itemPanel = new JPanel(new BorderLayout(5, 5));
        itemPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                new EmptyBorder(10, 10, 10, 10)
        ));
        itemPanel.setBackground(new Color(245, 245, 245));

        // --- Item Details ---
        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        JLabel priceLabel = new JLabel("₱" + df.format(price));
        priceLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        // --- Controls ---
        JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        JButton addButton = new JButton("Add to Order");
        addButton.setBackground(new Color(60, 179, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> {
            int quantity = (Integer) quantitySpinner.getValue();
            addItemToOrder(name, quantity);
            quantitySpinner.setValue(1); // Reset spinner after adding
        });

        // --- Layout ---
        JPanel detailsPanel = new JPanel(new GridLayout(2, 1));
        detailsPanel.setOpaque(false);
        detailsPanel.add(nameLabel);
        detailsPanel.add(priceLabel);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        controlPanel.setOpaque(false);
        controlPanel.add(new JLabel("Qty:"));
        controlPanel.add(quantitySpinner);
        controlPanel.add(addButton);

        itemPanel.add(detailsPanel, BorderLayout.CENTER);
        itemPanel.add(controlPanel, BorderLayout.SOUTH);

        return itemPanel;
    }

    /**
     * Creates the right-side panel for the order summary and actions.
     * @return The configured JPanel for the order summary.
     */
    private JPanel createEastPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.setPreferredSize(new Dimension(280, 0)); // Set preferred width

        // --- Header ---
        JLabel headerLabel = new JLabel("Your Order", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        // --- Order Summary Area ---
        orderSummaryArea = new JTextArea();
        orderSummaryArea.setEditable(false);
        orderSummaryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        orderSummaryArea.setBorder(new EmptyBorder(5, 5, 5, 5));
        JScrollPane scrollPane = new JScrollPane(orderSummaryArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- Totals Panel ---
        JPanel totalsPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        subtotalLabel = new JLabel("₱0.00");
        taxLabel = new JLabel("₱0.00");
        totalLabel = new JLabel("₱0.00");

        // Style labels
        Font totalFont = new Font("Arial", Font.BOLD, 14);
        subtotalLabel.setFont(totalFont);
        taxLabel.setFont(totalFont);
        totalLabel.setFont(totalFont);

        totalsPanel.add(new JLabel("Subtotal:"));
        totalsPanel.add(subtotalLabel);
        totalsPanel.add(new JLabel("tubo ko"));
        totalsPanel.add(taxLabel);
        totalsPanel.add(new JLabel("Total:"));
        totalsPanel.add(totalLabel);

        // --- button ---
        JButton clearButton = new JButton("Clear Order");
        clearButton.addActionListener(e -> clearOrder());

        JButton placeOrderButton = new JButton("Place Order");
        placeOrderButton.setBackground(new Color(30, 144, 255));
        placeOrderButton.setForeground(Color.WHITE);
        placeOrderButton.addActionListener(e -> placeOrder());

        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonsPanel.add(clearButton);
        buttonsPanel.add(placeOrderButton);


        JPanel southPanel = new JPanel(new BorderLayout(10, 10));
        southPanel.add(totalsPanel, BorderLayout.NORTH);
        southPanel.add(buttonsPanel, BorderLayout.SOUTH);
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    /**
     * Adds an item to the current order and updates the display.
     * @param itemName The name of the item to add.
     * @param quantity The quantity of the item.
     */
    private void addItemToOrder(String itemName, int quantity) {
        currentOrder.put(itemName, currentOrder.getOrDefault(itemName, 0) + quantity);
        updateOrderSummary();
    }

    /**
     * Clears the current order and resets the summary and totals.
     */
    private void clearOrder() {
        currentOrder.clear();
        updateOrderSummary();
    }

    /**
     * Simulates placing an order by showing a confirmation dialog.
     */
    private void placeOrder() {
        if (currentOrder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your order is empty!", "Empty Order", JOptionPane.WARNING_MESSAGE);
        } else {
            String message = "Your order has been placed successfully!\nTotal: " + totalLabel.getText();
            JOptionPane.showMessageDialog(this, message, "Order Placed", JOptionPane.INFORMATION_MESSAGE);
            clearOrder();
        }
    }

    /**
     * Updates the text area and total labels based on the current order.
     */
    private void updateOrderSummary() {
        StringBuilder summary = new StringBuilder();
        double subtotal = 0.0;

        summary.append(String.format("%-15s %3s %8s\n", "Item", "Qty", "Price"));
        summary.append("--------------------------------\n");

        for (Map.Entry<String, Integer> entry : currentOrder.entrySet()) {
            String itemName = entry.getKey();
            int quantity = entry.getValue();
            double price = menuItems.get(itemName);
            double itemTotal = price * quantity;
            subtotal += itemTotal;
            summary.append(String.format("%-15.15s %3d %8s\n", itemName, quantity, "₱" + df.format(itemTotal)));
        }

        double tax = subtotal * TAX_RATE;
        double total = subtotal + tax;

        orderSummaryArea.setText(summary.toString());
        subtotalLabel.setText("₱" + df.format(subtotal));
        taxLabel.setText("₱" + df.format(tax));
        totalLabel.setText("₱" + df.format(total));
    }


    /**
     * The main entry point for the application.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> {
            MENU app = new MENU();
            app.setVisible(true);
        });
    }
}