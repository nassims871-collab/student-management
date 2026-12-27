package student_management.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import student_management.entity.Student;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbc;

    public StudentRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Student> mapper = (rs, rowNum) -> {
        Student s = new Student();
        s.setId(rs.getInt("id"));
        s.setName(rs.getString("name"));
        s.setEmail(rs.getString("email"));
        s.setAge(rs.getObject("age") == null ? null : rs.getInt("age"));
        s.setCourse(rs.getString("course"));
        return s;
    };

    public List<Student> findAll() {
        return jdbc.query("SELECT id, name, email, age, course FROM students ORDER BY id", mapper);
    }

    public Student findById(Integer id) {
        List<Student> list = jdbc.query(
                "SELECT id, name, email, age, course FROM students WHERE id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public int insert(Student s) {
        return jdbc.update(
                "INSERT INTO students(name, email, age, course) VALUES(?,?,?,?)",
                s.getName(), s.getEmail(), s.getAge(), s.getCourse());
    }

    public int update(Integer id, Student s) {
        return jdbc.update(
                "UPDATE students SET name=?, email=?, age=?, course=? WHERE id=?",
                s.getName(), s.getEmail(), s.getAge(), s.getCourse(), id);
    }

    public int delete(Integer id) {
        return jdbc.update("DELETE FROM students WHERE id = ?", id);
    }
}