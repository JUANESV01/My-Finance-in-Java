package services;
import model.entities.Expense;
public interface IExpenseService {
    Expense crear(Expense e);
    void actualizar(Expense e);
    void setActivo(long id, boolean activo);
    Expense porId(long id);
    java.util.List<Expense> lista(boolean activos);
}
