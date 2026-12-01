package com.sai.spring_jdbc.repo;

import com.sai.spring_jdbc.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentRepo {

private final JdbcTemplate jdbcTemplate;

    public StudentRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addStudent(Student s1) {
        String sql = """
        INSERT INTO students (name, age, email)
        VALUES (?, ?, ?)
        """;

        return jdbcTemplate.update(
                sql,
                s1.getName(),
                s1.getAge(),
                s1.getEmail()
        );
    }
    public int updateStudent(Student s1) {
        String sql = "UPDATE students SET age = ? WHERE id = ?";
        return jdbcTemplate.update(sql, s1.getAge(), s1.getId());
    }


    public List<Student> getStudents() {
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql,new RowMapper<Student>() {
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setAge(rs.getInt("age"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                return student;
            }
        });
    }
}
