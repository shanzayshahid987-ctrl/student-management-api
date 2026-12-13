package student_.api;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

     private final StudentRepository studentRepository;

     public StudentService(StudentRepository studentRepository){
        this.studentRepository= studentRepository;
     }
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    // HTTP method GET services
    // returns the student with the designated ID defined by user
    public Student getStudentById(String enrollmentNumber) {
      return  studentRepository.findById(enrollmentNumber).orElse(null);
    }


    // return the list of students within same department
    public List<Student> getStudentByDepartment(String department) {
      return studentRepository.findByDepartment(department);
    }

    // returns the list of student wihtin same section
    public List<Student> getStudentBySection(String section) {
        return studentRepository.findBySection(section);
    }

    // add the new student- http method of PUT
    public Student addStudent(Student s) {
        if(s==null||s.getEnrollmentNumber().equals(null)||
            studentRepository.existsById(s.getEnrollmentNumber())){
                return null;
            }
         return studentRepository.save(s);

    }

    // HTTP method- PUT replace all the existing data except enrollment number
    public Student updateStudent(String enrollmentNumber, Student update) {
       if(!studentRepository.existsById(enrollmentNumber)){
        return null;
       }
       update.setEnrollmentNumber(enrollmentNumber);
       return studentRepository.save(update);
    }

    // HTTP methood- DELETE will remove the single student
    public Student deleteStudent(String enrollmentNumber) {
        Student s = getStudentById(enrollmentNumber);
        if(s!=null){
            studentRepository.delete(s);
        }
        return s;
    }

    // HTTP method- PATCH will change the field that user sent
    public Student patchStudent(String enrollmentNumber, Student patch) {
        Student exist = getStudentById(enrollmentNumber);
        if(exist==null){
            return null;
        }
        if (patch.getName() != null) {
            exist.setName(patch.getName());
        }
        if (patch.getFatherName() != null) {
            exist.setFatherName(patch.getFatherName());
        }
        if (patch.getDob() != null) {
            exist.setDob(patch.getDob());
        }
        if (patch.getEmail() != null) {
            exist.setEmail(patch.getEmail());
        }
        if (patch.getDepartment() != null) {
            exist.setDepartment(patch.getDepartment());
        }
        if (patch.getSection() != null) {
            exist.setSection(patch.getSection());
        }
        if (patch.getCgpa() != null) {
            exist.setCgpa(patch.getCgpa());
        }
        return studentRepository.save(exist);

    }

}
