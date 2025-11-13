package app.ui;
import model.entities.Expense;
import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
public class ExpenseTableModel extends AbstractTableModel {
    private final String[] cols = {"ID","Descripción","Valor","Fecha","Categoría","Activo"};
    private final List<Expense> data = new ArrayList<Expense>();
    private final DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    @Override public int getRowCount(){ return data.size(); }
    @Override public int getColumnCount(){ return cols.length; }
    @Override public String getColumnName(int c){ return cols[c]; }
    @Override
    public Object getValueAt(int r, int c){
        Expense e = data.get(r);
        if (c == 0) return e.getId();
        if (c == 1) return e.getDescripcion();
        if (c == 2) return e.getValor();
        if (c == 3) return e.getFecha()!=null? df.format(e.getFecha()) : "";
        if (c == 4) return e.getCategoria();
        if (c == 5) return e.isActivo();
        return "";
    }
    public void setData(List<Expense> list){
        data.clear(); if(list!=null) data.addAll(list); fireTableDataChanged();
    }
    public Expense getExpenseAt(int row){ return data.get(row); }
}
