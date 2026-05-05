package com.payrollSys;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PayrollGUI - Main Swing GUI Application for the Payroll System.
 * Displays employees and invoices in a JTable with Add, Remove, and Pay Stub generation.
 */
public class PayrollGUI extends JFrame {

    // ── Data ──────────────────────────────────────────────────────────────
    private final List<Payable> records = new ArrayList<>();

    // ── Table ─────────────────────────────────────────────────────────────
    private DefaultTableModel tableModel;
    private JTable table;

    // ── Colours ───────────────────────────────────────────────────────────
    private static final Color BG_DARK    = new Color(18, 22, 36);
    private static final Color BG_PANEL   = new Color(26, 32, 54);
    private static final Color BG_HEADER  = new Color(34, 42, 70);
    private static final Color ACCENT     = new Color(99, 179, 237);
    private static final Color ACCENT2    = new Color(72, 209, 204);
    private static final Color TEXT_MAIN  = new Color(226, 232, 240);
    private static final Color TEXT_DIM   = new Color(113, 128, 150);
    private static final Color BTN_ADD    = new Color(56, 161, 105);
    private static final Color BTN_REM    = new Color(229, 62, 62);
    private static final Color BTN_PAY    = new Color(49, 130, 206);
    private static final Color BTN_JSON   = new Color(159, 122, 234);

    // ── Constructor ───────────────────────────────────────────────────────
    public PayrollGUI() {
        super("Payroll System");
        applyGlobalLAF();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setBackground(BG_DARK);

        // Load persisted data
        records.addAll(PayrollData.loadData());

        buildUI();
        refreshTable();
        setVisible(true);
    }

    // ── Look & Feel ───────────────────────────────────────────────────────
    private void applyGlobalLAF() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        UIManager.put("Panel.background", BG_DARK);
        UIManager.put("OptionPane.background", BG_PANEL);
        UIManager.put("OptionPane.messageForeground", TEXT_MAIN);
    }

    // ── UI Construction ───────────────────────────────────────────────────
    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_DARK);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildTablePanel(), BorderLayout.CENTER);
        root.add(buildButtonBar(), BorderLayout.SOUTH);

        setContentPane(root);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

        JLabel title = new JLabel("PAYROLL MANAGEMENT SYSTEM");
        title.setFont(new Font("Monospaced", Font.BOLD, 22));
        title.setForeground(ACCENT);

        JLabel sub = new JLabel("Manage employees & invoices · Serialization enabled");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(TEXT_DIM);

        JPanel text = new JPanel(new GridLayout(2, 1, 0, 2));
        text.setOpaque(false);
        text.add(title);
        text.add(sub);
        header.add(text, BorderLayout.WEST);

        return header;
    }

    private JScrollPane buildTablePanel() {
        String[] cols = {"Type", "Name / Description", "Details", "Payment Amount"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(tableModel);
        table.setBackground(BG_PANEL);
        table.setForeground(TEXT_MAIN);
        table.setSelectionBackground(BG_HEADER);
        table.setSelectionForeground(ACCENT);
        table.setGridColor(new Color(45, 55, 85));
        table.setRowHeight(30);
        table.setFont(new Font("Monospaced", Font.PLAIN, 13));
        table.getTableHeader().setBackground(BG_HEADER);
        table.getTableHeader().setForeground(ACCENT2);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(160);
        table.getColumnModel().getColumn(1).setPreferredWidth(230);
        table.getColumnModel().getColumn(2).setPreferredWidth(480);
        table.getColumnModel().getColumn(3).setPreferredWidth(130);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(BG_DARK);
        scroll.getViewport().setBackground(BG_PANEL);
        scroll.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, new Color(45, 55, 85)));
        return scroll;
    }

    private JPanel buildButtonBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 14));
        bar.setBackground(BG_DARK);

        bar.add(styledButton("＋ Add Record", BTN_ADD, e -> showAddDialog()));
        bar.add(styledButton("✕ Remove Selected", BTN_REM, e -> removeSelected()));
        bar.add(styledButton("📄 Generate Pay Stub", BTN_PAY, e -> generatePayStub()));
        bar.add(styledButton("💾 Export JSON", BTN_JSON, e -> JsonExporter.exportToJson(records)));
        bar.add(styledButton("🔄 Save & Reload", ACCENT, e -> saveAndReload()));

        return bar;
    }

    private JButton styledButton(String label, Color color, ActionListener action) {
        JButton btn = new JButton(label);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(action);
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                btn.setBackground(color.brighter());
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });
        return btn;
    }

    // ── Table Refresh ─────────────────────────────────────────────────────
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Payable p : records) {
            tableModel.addRow(rowFor(p));
        }
    }

    private Object[] rowFor(Payable p) {
        if (p instanceof SalariedEmployee e)
            return new Object[]{"Salaried", e.getFullName(),
                "SSN: " + e.getSocialSecurityNumber() + " | Weekly Salary: $" + String.format("%.2f", e.getWeeklySalary()),
                String.format("$%.2f", e.getPaymentAmount())};

        if (p instanceof BasePlusCommissionEmployee e)
            return new Object[]{"Base+Commission", e.getFullName(),
                "SSN: " + e.getSocialSecurityNumber() + " | Sales: $" + String.format("%.2f", e.getGrossSales())
                    + " | Rate: " + e.getCommissionRate() + " | Base: $" + String.format("%.2f", e.getBaseSalary()),
                String.format("$%.2f", e.getPaymentAmount())};

        if (p instanceof CommissionEmployee e)
            return new Object[]{"Commission", e.getFullName(),
                "SSN: " + e.getSocialSecurityNumber() + " | Sales: $" + String.format("%.2f", e.getGrossSales())
                    + " | Rate: " + e.getCommissionRate(),
                String.format("$%.2f", e.getPaymentAmount())};

        if (p instanceof HourlyEmployee e)
            return new Object[]{"Hourly", e.getFullName(),
                "SSN: " + e.getSocialSecurityNumber() + " | Wage: $" + String.format("%.2f", e.getWage())
                    + " | Hours: " + e.getHours(),
                String.format("$%.2f", e.getPaymentAmount())};

        if (p instanceof Invoice inv)
            return new Object[]{"Invoice", inv.getPartDescription(),
                "Part#: " + inv.getPartNumber() + " | Qty: " + inv.getQuantity()
                    + " | Unit: $" + String.format("%.2f", inv.getPricePerItem()),
                String.format("$%.2f", inv.getPaymentAmount())};

        return new Object[]{"Unknown", p.toString(), "", String.format("$%.2f", p.getPaymentAmount())};
    }

    // ── Add Dialog ────────────────────────────────────────────────────────
    private void showAddDialog() {
        String[] types = {"Salaried Employee", "Hourly Employee",
                          "Commission Employee", "Base+Commission Employee", "Invoice"};
        String choice = (String) JOptionPane.showInputDialog(
                this, "Select record type:", "Add Record",
                JOptionPane.QUESTION_MESSAGE, null, types, types[0]);
        if (choice == null) return;

        try {
            switch (choice) {
                case "Salaried Employee"          -> addSalaried();
                case "Hourly Employee"            -> addHourly();
                case "Commission Employee"        -> addCommission();
                case "Base+Commission Employee"   -> addBasePlusCommission();
                case "Invoice"                    -> addInvoice();
            }
        } catch (InvalidSalaryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid Value", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values.",
                    "Number Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Individual add helpers ─────────────────────────────────────────────
    private void addSalaried() throws InvalidSalaryException {
        JTextField fn   = new JTextField();
        JTextField ln   = new JTextField();
        JTextField ssn  = new JTextField();
        JTextField sal  = new JTextField();
        Object[] fields = {"First Name:", fn, "Last Name:", ln, "SSN:", ssn, "Weekly Salary:", sal};
        if (JOptionPane.showConfirmDialog(this, fields, "Add Salaried Employee",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        records.add(new SalariedEmployee(fn.getText(), ln.getText(), ssn.getText(),
                Double.parseDouble(sal.getText())));
        refreshTable();
    }

    private void addHourly() throws InvalidSalaryException {
        JTextField fn  = new JTextField();
        JTextField ln  = new JTextField();
        JTextField ssn = new JTextField();
        JTextField wg  = new JTextField();
        JTextField hr  = new JTextField();
        Object[] fields = {"First Name:", fn, "Last Name:", ln, "SSN:", ssn, "Wage:", wg, "Hours:", hr};
        if (JOptionPane.showConfirmDialog(this, fields, "Add Hourly Employee",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        records.add(new HourlyEmployee(fn.getText(), ln.getText(), ssn.getText(),
                Double.parseDouble(wg.getText()), Double.parseDouble(hr.getText())));
        refreshTable();
    }

    private void addCommission() throws InvalidSalaryException {
        JTextField fn   = new JTextField();
        JTextField ln   = new JTextField();
        JTextField ssn  = new JTextField();
        JTextField gs   = new JTextField();
        JTextField cr   = new JTextField();
        Object[] fields = {"First Name:", fn, "Last Name:", ln, "SSN:", ssn, "Gross Sales:", gs, "Commission Rate:", cr};
        if (JOptionPane.showConfirmDialog(this, fields, "Add Commission Employee",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        records.add(new CommissionEmployee(fn.getText(), ln.getText(), ssn.getText(),
                Double.parseDouble(gs.getText()), Double.parseDouble(cr.getText())));
        refreshTable();
    }

    private void addBasePlusCommission() throws InvalidSalaryException {
        JTextField fn   = new JTextField();
        JTextField ln   = new JTextField();
        JTextField ssn  = new JTextField();
        JTextField gs   = new JTextField();
        JTextField cr   = new JTextField();
        JTextField bs   = new JTextField();
        Object[] fields = {"First Name:", fn, "Last Name:", ln, "SSN:", ssn,
                           "Gross Sales:", gs, "Commission Rate:", cr, "Base Salary:", bs};
        if (JOptionPane.showConfirmDialog(this, fields, "Add Base+Commission Employee",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        records.add(new BasePlusCommissionEmployee(fn.getText(), ln.getText(), ssn.getText(),
                Double.parseDouble(gs.getText()), Double.parseDouble(cr.getText()),
                Double.parseDouble(bs.getText())));
        refreshTable();
    }

    private void addInvoice() {
        JTextField pn   = new JTextField();
        JTextField pd   = new JTextField();
        JTextField qty  = new JTextField();
        JTextField ppi  = new JTextField();
        Object[] fields = {"Part Number:", pn, "Part Description:", pd, "Quantity:", qty, "Price Per Item:", ppi};
        if (JOptionPane.showConfirmDialog(this, fields, "Add Invoice",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        try {
            records.add(new Invoice(pn.getText(), pd.getText(),
                    Integer.parseInt(qty.getText()), Double.parseDouble(ppi.getText())));
            refreshTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values.",
                    "Number Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Remove ────────────────────────────────────────────────────────────
    private void removeSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record to remove.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Remove selected record?", "Confirm Remove", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            records.remove(row);
            refreshTable();
        }
    }

    // ── Pay Stub ──────────────────────────────────────────────────────────
    private void generatePayStub() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record to generate a pay stub.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Payable p = records.get(row);
        p.writeToFile();
        JOptionPane.showMessageDialog(this, "Pay stub written to paystub.txt",
                "Pay Stub Generated", JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Save & Reload ─────────────────────────────────────────────────────
    private void saveAndReload() {
        PayrollData.saveData(records);
        records.clear();
        records.addAll(PayrollData.loadData());
        refreshTable();
        JOptionPane.showMessageDialog(this,
                "Data saved to payroll_data.dat and reloaded successfully.",
                "Persistence", JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Entry Point ───────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(PayrollGUI::new);
    }
}
