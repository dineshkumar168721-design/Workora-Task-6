
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    static final String COLUMNS =
            "id, roll_no, full_name, course, study_year, email, cgpa";

    private final Connection connection;

    public StudentDao(Connection connection) {
        this.connection = connection;
    }

    // TODO 3: Get all students
    public List<Student> all() throws SQLException {
        List<Student> students = new ArrayList<>();

        String sql = "SELECT " + COLUMNS +
                     " FROM students ORDER BY roll_no";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {

            while (rows.next()) {
                students.add(read(rows));
            }
        }

        return students;
    }

    // Read one student from ResultSet
    static Student read(ResultSet row) throws SQLException {
        return new Student(
                row.getInt("id"),
                row.getString("roll_no"),
                row.getString("full_name"),
                row.getString("course"),
                row.getInt("study_year"),
                row.getString("email"),
                row.getDouble("cgpa")
        );
    }

    // TODO 4: Find student by roll number
    public Student find(String rollNo) throws SQLException {
        String sql = "SELECT " + COLUMNS +
                     " FROM students WHERE roll_no = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, rollNo);

            try (ResultSet rows = statement.executeQuery()) {
                if (rows.next()) {
                    return read(rows);
                }
            }
        }

        return null;
    }

    // TODO 5: Search students by name
    public List<Student> search(String part) throws SQLException {
        List<Student> students = new ArrayList<>();

        String sql = "SELECT " + COLUMNS +
                     " FROM students WHERE full_name LIKE ? ORDER BY full_name";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, "%" + part + "%");

            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    students.add(read(rows));
                }
            }
        }

        return students;
    }

    // TODO 6: Add student
    public int add(Student student) throws SQLException {
        String sql = "INSERT INTO students " +
                "(roll_no, full_name, course, study_year, email, cgpa) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, student.rollNo());
            statement.setString(2, student.fullName());
            statement.setString(3, student.course());
            statement.setInt(4, student.studyYear());
            statement.setString(5, student.email());
            statement.setDouble(6, student.cgpa());

            statement.executeUpdate();
        }

        return find(student.rollNo()).id();
    }

    // TODO 7: Update student
    public boolean update(Student student) throws SQLException {
        String sql = "UPDATE students SET full_name = ?, course = ?, " +
                "study_year = ?, email = ?, cgpa = ? WHERE roll_no = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, student.fullName());
            statement.setString(2, student.course());
            statement.setInt(3, student.studyYear());
            statement.setString(4, student.email());
            statement.setDouble(5, student.cgpa());
            statement.setString(6, student.rollNo());

            return statement.executeUpdate() == 1;
        }
    }

    // TODO 8: Delete student
    public boolean delete(String rollNo) throws SQLException {
        String sql = "DELETE FROM students WHERE roll_no = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, rollNo);

            return statement.executeUpdate() == 1;
        }
    }
}
