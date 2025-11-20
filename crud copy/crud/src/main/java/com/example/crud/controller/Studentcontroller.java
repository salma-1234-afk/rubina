package com.example.crud.controller;import com.example.crud.entity.Student;import com.example.crud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;import java.util.Optional;import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class Studentcontroller {
    @Autowired
    private StudentRepository studentRepository;
    @PostMapping("/api/students")
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Name is required");}
        if (student.getPercentage() < 0 || student.getPercentage() > 100) {
            return ResponseEntity.badRequest().body("Percentage must be between 0 and 100");}
        Student savedStudent = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);}
    @PostMapping("/api/auth/login")
    public ResponseEntity<?> loginStudent(@RequestBody Student loginData) {
        Optional<Student> student = studentRepository.findByNameAndPercentage(
            loginData.getName(), loginData.getPercentage());
        return student.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials"));}
    @GetMapping("/api/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());}
    @GetMapping("/api/students/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        return studentRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found"));}
    @PutMapping("/api/students/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id, @RequestBody Student updatedData) {
        if (updatedData.getName() == null || updatedData.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Name is required");}
        if (updatedData.getPercentage() < 0 || updatedData.getPercentage() > 100) {
            return ResponseEntity.badRequest().body("Percentage must be between 0 and 100");}
        return studentRepository.findById(id).map(student -> {
            student.setName(updatedData.getName());
            student.setPercentage(updatedData.getPercentage());
            studentRepository.save(student);
            return ResponseEntity.ok(student);}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found"));}
    @DeleteMapping("/api/students/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.ok("Student deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
    }
    @GetMapping("/api/students/search")
    public ResponseEntity<List<Student>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(studentRepository.findByNameContainingIgnoreCase(name));
    }
}