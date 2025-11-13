package app.ui;
import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import model.entities.Expense;
public class ExpenseDialog extends JDialog {
    private JTextField txtDescripcion, txtValor, txtFecha, txtCategoria;
    private JCheckBox chkActivo;
    private Expense expense;
    private boolean ok=false;
    public ExpenseDialog(Frame parent, Expense toEdit){
        super(parent, "Gasto", true);
        this.expense = toEdit;
        init();
        if(toEdit!=null) fill(toEdit);
        pack();
    }
    private void init(){
        JPanel form = new JPanel(new GridLayout(0,2,8,8));
        txtDescripcion = new JTextField();
        txtValor = new JTextField();
        txtFecha = new JTextField("");
        txtCategoria = new JTextField();
        chkActivo = new JCheckBox("Activo", true);
        form.add(new JLabel("Descripción:")); form.add(txtDescripcion);
        form.add(new JLabel("Valor:")); form.add(txtValor);
        form.add(new JLabel("Fecha (yyyy-MM-dd):")); form.add(txtFecha);
        form.add(new JLabel("Categoría:")); form.add(txtCategoria);
        form.add(new JLabel("Estado:")); form.add(chkActivo);
        JButton okBtn = new JButton("Guardar");
        JButton cancelBtn = new JButton("Cancelar");
        okBtn.addActionListener(e->onOK());
        cancelBtn.addActionListener(e->{ok=false; setVisible(false);} );
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(cancelBtn); south.add(okBtn);
        getContentPane().setLayout(new BorderLayout(10,10));
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(south, BorderLayout.SOUTH);
    }
    private void fill(Expense e){
        txtDescripcion.setText(e.getDescripcion());
        txtValor.setText(String.valueOf(e.getValor()));
        txtFecha.setText(e.getFecha()!=null? e.getFecha().toString() : "");
        txtCategoria.setText(e.getCategoria());
        chkActivo.setSelected(e.isActivo());
    }
    private Expense build(){
        Expense e = expense!=null? expense : new Expense();
        e.setDescripcion(txtDescripcion.getText().trim());
        e.setValor(Double.parseDouble(txtValor.getText().trim()));
        e.setFecha(LocalDate.parse(txtFecha.getText().trim()));
        e.setCategoria(txtCategoria.getText().trim());
        e.setActivo(chkActivo.isSelected());
        return e;
    }
    private void onOK(){
        try{
            this.expense = build();
            ok = true;
            setVisible(false);
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage());
        }
    }
    public boolean isOk(){ return ok; }
    public Expense getExpense(){ return expense; }
}
