package student_.api;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    // dependency injection
    // no object will be declared spring will create new each time
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // calling service class methods here
    // HTTP method- GET
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getStudents();
    }

    // returns the number with enrollment number declared as path variable
    @GetMapping("/{enrollmentNumber}")
    public ResponseEntity<Student> getStudentById(@PathVariable String enrollmentNumber) {
        Student s = studentService.getStudentById(enrollmentNumber);
        if (s == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(s);
    }

    // returns the list of students of given department declared as request
    // parameter
    @GetMapping(params = "department")
    public ResponseEntity<List<Student>> getStudentsByDepartment(@RequestParam String department) {
        List<Student> selected = studentService.getStudentByDepartment(department);
        return ResponseEntity.ok(selected);

    }

    // return the list of students within section
    @GetMapping(params = "section")
    public ResponseEntity<List<Student>> getStudentBySection(@RequestParam String section) {
        List<Student> selected = studentService.getStudentBySection(section);
        return ResponseEntity.ok(selected);

    }

    // mapping POST http method
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student s) {
        if (s == null || s.getEnrollmentNumber() == null || s.getEnrollmentNumber().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Student save = studentService.addStudent(s);
        if (save == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(save);
    }

    // mapping PUT http method
    @PutMapping("/{enrollmentNumber}")
    public ResponseEntity<Student> updateStudent(@PathVariable String enrollmentNumber,
            @RequestBody Student s) {
        Student updated = studentService.updateStudent(enrollmentNumber, s);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // mapping PATCH http method
    @PatchMapping("/{enrollmentNumber}")
    public ResponseEntity<Student> patchStudent(@PathVariable String enrollmentNumber,
            @RequestBody Student s) {
        Student patched = studentService.patchStudent(enrollmentNumber, s);
        if (patched == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(patched);
    }

    // mapping DELETE http method
    @DeleteMapping("/{enrollmentNumber}")
    public ResponseEntity<Void> deleteStudent(@PathVariable String enrollmentNumber) {
        Student delete = studentService.deleteStudent(enrollmentNumber);
        if (delete == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}
