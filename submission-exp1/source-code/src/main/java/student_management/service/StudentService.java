package student_management.service;

import org.springframework.stereotype.Service;
import student_management.entity.Student;
import student_management.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) { this.repo = repo; }

    public List<Student> findAll() { return repo.findAll(); }
    public Student findById(Integer id) { return repo.findById(id); }
    public void create(Student s) { repo.insert(s); }
    public boolean update(Integer id, Student s) { return repo.update(id, s) > 0; }
    public boolean delete(Integer id) { return repo.delete(id) > 0; }
}