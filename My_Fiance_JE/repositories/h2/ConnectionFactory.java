package repositories.h2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class ConnectionFactory {
    private static final String URL = "jdbc:h2:./data/gastosdb;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASS = "";
    static {
        try (Connection c = getConnection()) {
            ensureSchema(c);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    private static void ensureSchema(Connection c) throws SQLException {
        String ddlExpenses = ""
            + "CREATE TABLE IF NOT EXISTS expenses ("
            + "  id IDENTITY PRIMARY KEY,"
            + "  descripcion VARCHAR(255) NOT NULL,"
            + "  valor DOUBLE NOT NULL,"
            + "  fecha DATE NOT NULL,"
            + "  categoria VARCHAR(100) NOT NULL,"
            + "  activo BOOLEAN NOT NULL DEFAULT TRUE"
            + ");";
        String ddlIncomes = ""
            + "CREATE TABLE IF NOT EXISTS incomes ("
            + "  id IDENTITY PRIMARY KEY,"
            + "  descripcion VARCHAR(255) NOT NULL,"
            + "  valor DOUBLE NOT NULL,"
            + "  fecha DATE NOT NULL,"
            + "  categoria VARCHAR(100) NOT NULL,"
            + "  activo BOOLEAN NOT NULL DEFAULT TRUE"
            + ");";
        try (Statement st = c.createStatement()) {
            st.execute(ddlExpenses);
            st.execute(ddlIncomes);
        }
    }
}
