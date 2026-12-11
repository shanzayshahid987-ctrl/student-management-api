package student_.api;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents() {
        return students;
    }

    // HTTP method GET services
    // returns the student with the designated ID defined by user
    public Student getStudentById(String enrollmentNumber) {
        for (Student s : students) {
            if (s.getEnrollmentNumber().equals(enrollmentNumber)) {
                return s;
            }
        }
        return null;
    }

    // return the list of students within same department
    public List<Student> getStudentByDepartment(String department) {
        List<Student> studentt = new ArrayList<>();
        for (Student s : students) {
            if (s.getDepartment().equals(department)) {
                studentt.add(s);
            }
        }
        return studentt;
    }

    // returns the list of student wihtin same section
    public List<Student> getStudentBySection(String section) {
        List<Student> studentt = new ArrayList<>();
        for (Student s : students) {
            if (s.getSection().equals(section)) {
                studentt.add(s);
            }
        }
        return studentt;
    }

    // add the new student- http method of PUT
    public Student addStudent(Student s) {
        if(s!=null){
        students.add(s);
        return s;
        }
        return null;

    }

    // HTTP method- PUT replace all the existing data except enrollment number
    public Student updateStudent(String enrollmentNumber, Student update) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getEnrollmentNumber().equals(enrollmentNumber)) {
                update.setEnrollmentNumber(enrollmentNumber);
                students.set(i, update);
                return update;

            }
        }
        return null;
    }

    // HTTP methood- DELETE will remove the single student
    public Student deleteStudent(String enrollmentNumber) {
        Student s = getStudentById(enrollmentNumber);
        if(s!=null){
            students.remove(s);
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
        return exist;

    }

}
