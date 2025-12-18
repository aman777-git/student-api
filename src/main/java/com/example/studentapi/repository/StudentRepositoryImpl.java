package com.example.studentapi.repository;

import com.example.studentapi.model.Student;
import com.example.studentapi.rowmapper.StudentRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.*;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;
    private final StudentRowMapper rowMapper = new StudentRowMapper();

    public StudentRepositoryImpl(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("students")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public Student save(Student student) {
        Map<String, Object> params = new HashMap<>();
        params.put("first_name", student.getFirstName());
        params.put("last_name", student.getLastName());
        params.put("email", student.getEmail());
        params.put("enrollment_date", student.getEnrollmentDate());
        Number newId = simpleJdbcInsert.executeAndReturnKey(params);
        student.setId(newId.intValue());
        return student;
    }

    @Override
    public Optional<Student> findById(Integer id) {
        String sql = "SELECT id, first_name, last_name, email, enrollment_date FROM students WHERE id = ?";
        List<Student> list = jdbcTemplate.query(sql, rowMapper, id);
        return list.stream().findFirst();
    }

    @Override
    public List<Student> findAll() {
        String sql = "SELECT id, first_name, last_name, email, enrollment_date FROM students ORDER BY id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public int update(Student student) {
        String sql = "UPDATE students SET first_name = ?, last_name = ?, email = ?, enrollment_date = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getEnrollmentDate(),
                student.getId());
    }

    @Override
    public int deleteById(Integer id) {
        String sql = "DELETE FROM students WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    @Override
    public boolean existsById(Integer id) {
        String sql = "SELECT count(1) FROM students WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }
}
