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

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    //dependency injection 
    //no object will be declared spring will create new each time 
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
    public Student getStudentById(@PathVariable String enrollmentNumber) {
        return studentService.getStudentById(enrollmentNumber);
    }

    // returns the list of students of given department declared as request
    // parameter
    @GetMapping(params = "department")
    public List<Student> getStudentsByDepartment(@RequestParam String department) {
        return studentService.getStudentByDepartment(department);
    }

    // return the list of students within section
    @GetMapping(params = "section")
    public List<Student> getStudentsBySection(@RequestParam String section) {
        return studentService.getStudentBySection(section);
    }

    //mapping POST http method
    @PostMapping
    public Student addStudent(@RequestBody Student s) {
        return studentService.addStudent(s);
    }

    //mapping PUT http method
    @PutMapping("/{enrollmentNumber}")
    public Student updateStudent(@PathVariable String enrollmentNumber,
            @RequestBody Student s) {
        return studentService.updateStudent(enrollmentNumber, s);
    }

    //mapping PATCH http method
    @PatchMapping("/{enrollmentNumber}")
    public Student patchStudent(@PathVariable String enrollmentNumber,
            @RequestBody Student s) {
        return studentService.patchStudent(enrollmentNumber, s);
    }

    //mapping DELETE http method
    @DeleteMapping("/{enrollmentNumber}")
    public Student deleteStudent(@PathVariable String enrollmentNumber) {
        return studentService.deleteStudent(enrollmentNumber);
    }

}
