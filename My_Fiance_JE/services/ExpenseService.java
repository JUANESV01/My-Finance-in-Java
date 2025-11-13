package services;
import model.entities.Expense;
import repositories.IExpenseRepository;
import repositories.h2.ExpenseRepositoryH2;
public class ExpenseService implements IExpenseService {
    private final IExpenseRepository repo;
    public ExpenseService(IExpenseRepository repo){ this.repo = repo; }
    public ExpenseService(){ this(new ExpenseRepositoryH2()); }
    @Override public Expense crear(Expense e){ return repo.create(e); }
    @Override public void actualizar(Expense e){ repo.update(e); }
    @Override public void setActivo(long id, boolean activo){ repo.setActivo(id, activo); }
    @Override public Expense porId(long id){ return repo.findById(id); }
    @Override public java.util.List<Expense> lista(boolean activos){ return repo.findAll(activos); }
}
