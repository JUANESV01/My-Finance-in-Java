package app.ui;
import model.entities.Expense;
import model.entities.Income;
import services.ExpenseService;
import services.IncomeService;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.*;
public class ComparisonReportFrame extends JFrame {
    private final ExpenseService expenseService;
    private final IncomeService incomeService;
    private final boolean onlyActive;
    public ComparisonReportFrame(ExpenseService expSrv, IncomeService incSrv, boolean onlyActive){
        this.expenseService = expSrv;
        this.incomeService = incSrv;
        this.onlyActive = onlyActive;
        setTitle("Reporte Comparativo: Ingresos vs Gastos por mes");
        setSize(1000, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Map<String, Double> gastos = totalPorMesGastos();
        Map<String, Double> ingresos = totalPorMesIngresos();
        Set<String> meses = new TreeSet<String>();
        meses.addAll(gastos.keySet());
        meses.addAll(ingresos.keySet());
        setContentPane(new DualBarChartPanel(meses, ingresos, gastos));
    }
    private Map<String, Double> totalPorMesGastos(){
        Map<String, Double> totals = new TreeMap<String, Double>();
        for (Expense g : expenseService.lista(onlyActive)) {
            LocalDate d = g.getFecha();
            if (d == null) continue;
            String key = d.getYear() + "-" + String.format("%02d", d.getMonthValue());
            Double prev = totals.get(key);
            if (prev == null) prev = 0.0;
            totals.put(key, prev + g.getValor());
        }
        return totals;
    }
    private Map<String, Double> totalPorMesIngresos(){
        Map<String, Double> totals = new TreeMap<String, Double>();
        for (Income inc : incomeService.lista(onlyActive)) {
            LocalDate d = inc.getFecha();
            if (d == null) continue;
            String key = d.getYear() + "-" + String.format("%02d", d.getMonthValue());
            Double prev = totals.get(key);
            if (prev == null) prev = 0.0;
            totals.put(key, prev + inc.getValor());
        }
        return totals;
    }
    static class DualBarChartPanel extends JPanel {
        private final java.util.List<String> labels;
        private final Map<String, Double> ingresos;
        private final Map<String, Double> gastos;
        DualBarChartPanel(Set<String> orderedLabels, Map<String, Double> ingresos, Map<String, Double> gastos) {
            this.labels = new ArrayList<String>(orderedLabels);
            this.ingresos = ingresos;
            this.gastos = gastos;
            setBackground(Color.WHITE);
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            int left = 70, right = 30, top = 50, bottom = 90;
            int plotW = w - left - right, plotH = h - top - bottom;
            g2.setColor(Color.BLACK);
            g2.drawLine(left, h - bottom, w - right, h - bottom);
            g2.drawLine(left, h - bottom, left, top);
            double max = 0;
            for (String k : labels) {
                double inc = ingresos.containsKey(k) ? ingresos.get(k) : 0.0;
                double gas = gastos.containsKey(k) ? gastos.get(k) : 0.0;
                if (inc > max) max = inc;
                if (gas > max) max = gas;
            }
            if (max <= 0) max = 1;
            g2.setColor(new Color(230,230,230));
            for (int i=1;i<=5;i++){
                int y = (int)(h - bottom - (plotH*(i/5.0)));
                g2.drawLine(left, y, w - right, y);
            }
            int n = Math.max(1, labels.size());
            int gap = 12;
            int groupW = Math.max(24, (plotW - (n+1)*gap)/n);
            int barW = Math.max(10, (groupW - 6)/2);
            FontMetrics fm = g2.getFontMetrics();
            int x = left + gap;
            for (String k : labels) {
                double inc = ingresos.containsKey(k) ? ingresos.get(k) : 0.0;
                double gas = gastos.containsKey(k) ? gastos.get(k) : 0.0;
                int incH = (int)Math.round(plotH * (inc / max));
                int gasH = (int)Math.round(plotH * (gas / max));
                int baseY = h - bottom;
                int x1 = x;
                int y1 = baseY - incH;
                g2.setColor(new Color(80, 180, 120));
                g2.fillRect(x1, y1, barW, incH);
                g2.setColor(Color.DARK_GRAY); g2.drawRect(x1, y1, barW, incH);
                int x2 = x + barW + 6;
                int y2 = baseY - gasH;
                g2.setColor(new Color(220, 120, 120));
                g2.fillRect(x2, y2, barW, gasH);
                g2.setColor(Color.DARK_GRAY); g2.drawRect(x2, y2, barW, gasH);
                int tw = fm.stringWidth(k);
                g2.setColor(Color.BLACK);
                g2.drawString(k, x + (groupW - tw)/2, baseY + fm.getAscent() + 14);
                x += groupW + gap;
            }
            g2.setColor(Color.BLACK);
            g2.drawString("Ingresos", left + 10, top - 20);
            g2.setColor(new Color(80,180,120)); g2.fillRect(left + 80, top - 32, 14, 14);
            g2.setColor(Color.BLACK); g2.drawRect(left + 80, top - 32, 14, 14);
            g2.setColor(Color.BLACK);
            g2.drawString("Gastos", left + 120, top - 20);
            g2.setColor(new Color(220,120,120)); g2.fillRect(left + 175, top - 32, 14, 14);
            g2.setColor(Color.BLACK); g2.drawRect(left + 175, top - 32, 14, 14);
            String maxStr = String.format("%.0f", max);
            g2.setColor(Color.BLACK);
            g2.drawString("0", left - fm.stringWidth("0") - 6, h - bottom);
            g2.drawString(maxStr, left - fm.stringWidth(maxStr) - 6, top + fm.getAscent());
            g2.dispose();
        }
    }
}
