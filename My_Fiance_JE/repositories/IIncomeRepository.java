package repositories;
import model.entities.Income;
public interface IIncomeRepository {
    Income create(Income e);
    void update(Income e);
    void setActivo(long id, boolean activo);
    Income findById(long id);
    java.util.List<Income> findAll(boolean onlyActive);
}
