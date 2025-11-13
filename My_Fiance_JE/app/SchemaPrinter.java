package app;
public class SchemaPrinter {
    public static final String DDL = ""
        + "CREATE TABLE IF NOT EXISTS expenses ("
        + "  id IDENTITY PRIMARY KEY,"
        + "  descripcion VARCHAR(255) NOT NULL,"
        + "  valor DOUBLE NOT NULL,"
        + "  fecha DATE NOT NULL,"
        + "  categoria VARCHAR(100) NOT NULL,"
        + "  activo BOOLEAN NOT NULL DEFAULT TRUE"
        + ");\n"
        + "CREATE TABLE IF NOT EXISTS incomes ("
        + "  id IDENTITY PRIMARY KEY,"
        + "  descripcion VARCHAR(255) NOT NULL,"
        + "  valor DOUBLE NOT NULL,"
        + "  fecha DATE NOT NULL,"
        + "  categoria VARCHAR(100) NOT NULL,"
        + "  activo BOOLEAN NOT NULL DEFAULT TRUE"
        + ");";
    public static void main(String[] args) {
        System.out.println("-- DDL que usa la app al iniciar --");
        System.out.println(DDL);
    }
}
