package student_management.controller;

// Experiment 3: feature branch test comment

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import student_management.entity.Student;
import student_management.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) { this.service = service; }

    @GetMapping
    public List<Student> list() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable Integer id) {
        Student s = service.findById(id);
        return s == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(s);
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student s) {
        service.create(s);
        return ResponseEntity.status(201).body(s);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Integer id, @RequestBody Student s) {
        if (!service.update(id, s)) return ResponseEntity.notFound().build();
        s.setId(id);
        return ResponseEntity.ok(s);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        return service.delete(id) ? ResponseEntity.noContent().build()
                                  : ResponseEntity.notFound().build();
    }
}