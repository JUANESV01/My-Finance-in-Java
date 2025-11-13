package app.ui;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import model.entities.Expense;
import model.entities.Income;
import services.ExpenseService;
import services.IncomeService;
public class MainFrame extends JFrame {
    private final ExpenseService expenseService;
    private final IncomeService incomeService;
    private final ExpenseTableModel gastosModel = new ExpenseTableModel();
    private JTable gastosTable;
    private JCheckBox chkGastosActivos;
    private final IncomeTableModel ingresosModel = new IncomeTableModel();
    private JTable ingresosTable;
    private JCheckBox chkIngresosActivos;
    public MainFrame(ExpenseService expenseService) {
        this.expenseService = expenseService;
        this.incomeService = new IncomeService();
        setTitle("My Finance Java Edition by RTK");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        initUI();
        refreshGastos();
        refreshIngresos();
    }
    private void initUI() {
        gastosTable = new JTable(gastosModel);
        JScrollPane spGastos = new JScrollPane(gastosTable);
        JButton btnAddGasto = new JButton("Agregar Gasto");
        JButton btnEditGasto = new JButton("Editar Gasto");
        JButton btnToggleGasto = new JButton("Activar/Desactivar");
        JButton btnReporteGastos = new JButton("Reporte Gastos");
        chkGastosActivos = new JCheckBox("Mostrar solo activos", true);
        btnAddGasto.addActionListener(e -> onAddGasto());
        btnEditGasto.addActionListener(e -> onEditGasto());
        btnToggleGasto.addActionListener(e -> onToggleGasto());
        btnReporteGastos.addActionListener(e -> onReporteGastos());
        chkGastosActivos.addActionListener(e -> refreshGastos());
        JPanel topGastos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topGastos.add(btnAddGasto);
        topGastos.add(btnEditGasto);
        topGastos.add(btnToggleGasto);
        topGastos.add(btnReporteGastos);
        topGastos.add(chkGastosActivos);
        JPanel gastosPanel = new JPanel(new BorderLayout(10,10));
        gastosPanel.add(topGastos, BorderLayout.NORTH);
        gastosPanel.add(spGastos, BorderLayout.CENTER);
        ingresosTable = new JTable(ingresosModel);
        JScrollPane spIngresos = new JScrollPane(ingresosTable);
        JButton btnAddIngreso = new JButton("Agregar Ingreso");
        JButton btnEditIngreso = new JButton("Editar Ingreso");
        JButton btnToggleIngreso = new JButton("Activar/Desactivar");
        chkIngresosActivos = new JCheckBox("Mostrar solo activos", true);
        btnAddIngreso.addActionListener(e -> onAddIngreso());
        btnEditIngreso.addActionListener(e -> onEditIngreso());
        btnToggleIngreso.addActionListener(e -> onToggleIngreso());
        chkIngresosActivos.addActionListener(e -> refreshIngresos());
        JPanel topIngresos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topIngresos.add(btnAddIngreso);
        topIngresos.add(btnEditIngreso);
        topIngresos.add(btnToggleIngreso);
        topIngresos.add(chkIngresosActivos);
        JPanel ingresosPanel = new JPanel(new BorderLayout(10,10));
        ingresosPanel.add(topIngresos, BorderLayout.NORTH);
        ingresosPanel.add(spIngresos, BorderLayout.CENTER);
        JButton btnReporteComparativo = new JButton("Reporte: Ingresos vs Gastos");
        btnReporteComparativo.addActionListener(e -> onReporteComparativo());
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnReporteComparativo);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Gastos", gastosPanel);
        tabs.addTab("Ingresos", ingresosPanel);
        getContentPane().setLayout(new BorderLayout(10,10));
        getContentPane().add(tabs, BorderLayout.CENTER);
        getContentPane().add(south, BorderLayout.SOUTH);
    }
    private void onAddGasto() {
        ExpenseDialog dlg = new ExpenseDialog(this, null);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
        if (dlg.isOk()) {
            Expense e = dlg.getExpense();
            if (e.getFecha() == null) e.setFecha(LocalDate.now());
            expenseService.crear(e);
            refreshGastos();
        }
    }
    private void onEditGasto() {
        int row = gastosTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un gasto."); return; }
        Expense selected = gastosModel.getExpenseAt(row);
        ExpenseDialog dlg = new ExpenseDialog(this, selected);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
        if (dlg.isOk()) {
            expenseService.actualizar(dlg.getExpense());
            refreshGastos();
        }
    }
    private void onToggleGasto() {
        int row = gastosTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un gasto."); return; }
        Expense e = gastosModel.getExpenseAt(row);
        expenseService.setActivo(e.getId(), !e.isActivo());
        refreshGastos();
    }
    private void onReporteGastos() {
        ReportFrame rf = new ReportFrame(expenseService, chkGastosActivos.isSelected());
        rf.setLocationRelativeTo(this);
        rf.setVisible(true);
    }
    private void refreshGastos() {
        boolean onlyActive = chkGastosActivos.isSelected();
        List<Expense> list = expenseService.lista(onlyActive);
        gastosModel.setData(list);
    }
    private void onAddIngreso() {
        IncomeDialog dlg = new IncomeDialog(this, null);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
        if (dlg.isOk()) {
            Income e = dlg.getIncome();
            if (e.getFecha() == null) e.setFecha(LocalDate.now());
            incomeService.crear(e);
            refreshIngresos();
        }
    }
    private void onEditIngreso() {
        int row = ingresosTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un ingreso."); return; }
        Income selected = ingresosModel.getIncomeAt(row);
        IncomeDialog dlg = new IncomeDialog(this, selected);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
        if (dlg.isOk()) {
            incomeService.actualizar(dlg.getIncome());
            refreshIngresos();
        }
    }
    private void onToggleIngreso() {
        int row = ingresosTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un ingreso."); return; }
        Income e = ingresosModel.getIncomeAt(row);
        incomeService.setActivo(e.getId(), !e.isActivo());
        refreshIngresos();
    }
    private void refreshIngresos() {
        boolean onlyActive = chkIngresosActivos.isSelected();
        List<Income> list = incomeService.lista(onlyActive);
        ingresosModel.setData(list);
    }
    private void onReporteComparativo() {
        ComparisonReportFrame rf = new ComparisonReportFrame(expenseService, incomeService, true);
        rf.setLocationRelativeTo(this);
        rf.setVisible(true);
    }
}
