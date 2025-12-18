package factory;

public class DatabaseFactory {
    public static IDatabase createDatabase(DatabaseType type) {
        return switch (type) {
            case SQL_SERVER -> new SqlServerDatabase();
            case ORACLE -> new OracleDatabase();
            default -> throw new IllegalArgumentException("Unknown database type: " + type);
        };
    }
}
