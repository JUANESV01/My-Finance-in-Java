package services;
import model.entities.Income;
public interface IIncomeService {
    Income crear(Income e);
    void actualizar(Income e);
    void setActivo(long id, boolean activo);
    Income porId(long id);
    java.util.List<Income> lista(boolean activos);
}
