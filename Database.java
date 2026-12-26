
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class Database {

    public static final String DEFAULT_URL = "jdbc:sqlite:school.db";
    public static final Path FOLDER = Path.of("java_students_seed_v1");

    private Database() {
    }

    static String url() {
        String url = System.getenv("STUDENTS_DB_URL");
        return url == null || url.isBlank() ? DEFAULT_URL : url;
    }

    // TODO 1: Connect to database
    static Connection connect(String url, String user, String password)
            throws SQLException {

        return DriverManager.getConnection(url, user, password);
    }

    // TODO 2: Create table and insert sample students
    static boolean setup(Connection connection, Path schema, Path seed)
            throws SQLException, IOException {

        if (tableExists(connection)) {
            return false;
        }

        List<String> all = new ArrayList<>(statements(schema));
        all.addAll(statements(seed));

        connection.setAutoCommit(false);

        try {
            for (String sql : all) {
                try (PreparedStatement statement =
                             connection.prepareStatement(sql)) {

                    statement.executeUpdate();
                }
            }

            connection.commit();

        } catch (SQLException exception) {

            connection.rollback();
            throw exception;

        } finally {

            connection.setAutoCommit(true);
        }

        return true;
    }

    // Check whether students table exists
    static boolean tableExists(Connection connection) throws SQLException {

        try (ResultSet tables = connection.getMetaData().getTables(
                connection.getCatalog(),
                null,
                "students",
                new String[]{"TABLE"})) {

            return tables.next();
        }
    }

    // Read SQL statements from file
    static List<String> statements(Path file) throws IOException {

        StringBuilder text = new StringBuilder();

        for (String line : Files.readAllLines(
                file, StandardCharsets.UTF_8)) {

            if (!line.strip().startsWith("--")) {
                text.append(line).append('\n');
            }
        }

        List<String> statements = new ArrayList<>();

        for (String part : text.toString().split(";")) {

            if (!part.isBlank()) {
                statements.add(part.strip());
            }
        }

        return statements;
    }
}
