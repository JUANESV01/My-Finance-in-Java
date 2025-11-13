package app;
import app.ui.MainFrame;
import services.ExpenseService;
import javax.swing.SwingUtilities;
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override public void run() {
                MainFrame f = new MainFrame(new ExpenseService());
                f.setLocationRelativeTo(null);
                f.setVisible(true);
            }
        });
    }
}
