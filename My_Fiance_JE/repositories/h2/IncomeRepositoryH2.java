package repositories.h2;
import model.entities.Income;
import repositories.IIncomeRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class IncomeRepositoryH2 implements IIncomeRepository {
    @Override
    public Income create(Income e) {
        String sql = "INSERT INTO incomes (descripcion, valor, fecha, categoria, activo) VALUES (?,?,?,?,?)";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getDescripcion());
            ps.setDouble(2, e.getValor());
            ps.setDate(3, Date.valueOf(e.getFecha()));
            ps.setString(4, e.getCategoria());
            ps.setBoolean(5, e.isActivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setId(rs.getLong(1));
            }
            return e;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    @Override
    public void update(Income e) {
        String sql = "UPDATE incomes SET descripcion=?, valor=?, fecha=?, categoria=?, activo=? WHERE id=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getDescripcion());
            ps.setDouble(2, e.getValor());
            ps.setDate(3, Date.valueOf(e.getFecha()));
            ps.setString(4, e.getCategoria());
            ps.setBoolean(5, e.isActivo());
            ps.setLong(6, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    @Override
    public void setActivo(long id, boolean activo) {
        String sql = "UPDATE incomes SET activo=? WHERE id=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBoolean(1, activo);
            ps.setLong(2, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    @Override
    public Income findById(long id) {
        String sql = "SELECT id, descripcion, valor, fecha, categoria, activo FROM incomes WHERE id=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
                return null;
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    @Override
    public List<Income> findAll(boolean onlyActive) {
        List<Income> res = new ArrayList<Income>();
        String sql = "SELECT id, descripcion, valor, fecha, categoria, activo FROM incomes";
        if (onlyActive) sql += " WHERE activo=TRUE";
        sql += " ORDER BY fecha DESC, id DESC";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) res.add(map(rs));
            return res;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    private Income map(ResultSet rs) throws SQLException {
        Income e = new Income();
        e.setId(rs.getLong("id"));
        e.setDescripcion(rs.getString("descripcion"));
        e.setValor(rs.getDouble("valor"));
        e.setFecha(rs.getDate("fecha").toLocalDate());
        e.setCategoria(rs.getString("categoria"));
        e.setActivo(rs.getBoolean("activo"));
        return e;
    }
}
