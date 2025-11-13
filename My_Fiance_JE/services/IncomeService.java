package services;
import model.entities.Income;
import repositories.IIncomeRepository;
import repositories.h2.IncomeRepositoryH2;
public class IncomeService implements IIncomeService {
    private final IIncomeRepository repo;
    public IncomeService(IIncomeRepository repo){ this.repo = repo; }
    public IncomeService(){ this(new IncomeRepositoryH2()); }
    @Override public Income crear(Income e){ return repo.create(e); }
    @Override public void actualizar(Income e){ repo.update(e); }
    @Override public void setActivo(long id, boolean activo){ repo.setActivo(id, activo); }
    @Override public Income porId(long id){ return repo.findById(id); }
    @Override public java.util.List<Income> lista(boolean activos){ return repo.findAll(activos); }
}
