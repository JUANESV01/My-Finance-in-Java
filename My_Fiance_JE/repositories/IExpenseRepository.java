package repositories;
import model.entities.Expense;
public interface IExpenseRepository {
    Expense create(Expense e);
    void update(Expense e);
    void setActivo(long id, boolean activo);
    Expense findById(long id);
    java.util.List<Expense> findAll(boolean onlyActive);
}
