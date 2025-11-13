package app.ui;
import model.entities.Expense;
import services.ExpenseService;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public class ReportFrame extends JFrame {
    private final ExpenseService service;
    private final boolean onlyActive;
    public ReportFrame(ExpenseService service, boolean onlyActive){
        this.service = service;
        this.onlyActive = onlyActive;
        setTitle("Reporte - Gastos por mes" + (onlyActive ? " (activos)" : " (todos)"));
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Map<String, Double> totals = buildTotals();
        setContentPane(new ChartPanel(totals));
    }
    private Map<String, Double> buildTotals() {
        List<Expense> list = service.lista(onlyActive);
        Map<String, Double> totals = new TreeMap<String, Double>();
        for (Expense g : list) {
            LocalDate d = g.getFecha();
            if (d == null) continue;
            String key = d.getYear() + "-" + String.format("%02d", d.getMonthValue());
            Double prev = totals.get(key);
            if (prev == null) prev = 0.0;
            totals.put(key, prev + g.getValor());
        }
        return totals;
    }
    static class ChartPanel extends JPanel {
        private final Map<String, Double> data;
        ChartPanel(Map<String, Double> data) {
            this.data = data;
            setBackground(Color.WHITE);
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (data == null || data.isEmpty()) {
                g2.setColor(Color.DARK_GRAY);
                g2.drawString("Sin datos para mostrar.", 20, 40);
                g2.dispose();
                return;
            }
            int w = getWidth();
            int h = getHeight();
            int left = 70, right = 30, top = 40, bottom = 80;
            int plotW = w - left - right;
            int plotH = h - top - bottom;
            g2.setColor(Color.BLACK);
            g2.drawLine(left, h - bottom, w - right, h - bottom);
            g2.drawLine(left, h - bottom, left, top);
            double max = 0;
            for (double v : data.values()) {
                if (v > max) max = v;
            }
            if (max <= 0) max = 1.0;
            g2.setColor(new Color(230,230,230));
            for (int i = 1; i <= 5; i++) {
                int y = (int) (h - bottom - (plotH * (i / 5.0)));
                g2.drawLine(left, y, w - right, y);
            }
            int n = data.size();
            int gap = 10;
            int barW = Math.max(10, (plotW - (n + 1) * gap) / Math.max(n, 1));
            int x = left + gap;
            FontMetrics fm = g2.getFontMetrics();
            int labelY = h - bottom + fm.getAscent() + 12;
            g2.setColor(new Color(100, 140, 240));
            for (java.util.Map.Entry<String, Double> e : data.entrySet()) {
                double value = e.getValue();
                int barH = (int) Math.round(plotH * (value / max));
                int y = h - bottom - barH;
                g2.fillRect(x, y, barW, barH);
                g2.setColor(Color.DARK_GRAY);
                g2.drawRect(x, y, barW, barH);
                String key = e.getKey();
                int tw = fm.stringWidth(key);
                int tx = x + (barW - tw) / 2;
                g2.setColor(Color.BLACK);
                g2.drawString(key, Math.max(left, tx), labelY);
                String valStr = String.format("%.0f", value);
                int vt = fm.stringWidth(valStr);
                g2.setColor(new Color(30,30,30));
                g2.drawString(valStr, x + (barW - vt) / 2, y - 5);
                x += barW + gap;
                g2.setColor(new Color(100, 140, 240));
            }
            g2.setColor(Color.BLACK);
            g2.drawString("0", left - fm.stringWidth("0") - 6, h - bottom);
            String maxStr = String.format("%.0f", max);
            g2.drawString(maxStr, left - fm.stringWidth(maxStr) - 6, top + fm.getAscent());
            g2.dispose();
        }
    }
}
