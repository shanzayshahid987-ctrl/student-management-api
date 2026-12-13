package student_.api;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {

    List<Student> findByDepartment(String department);

    List<Student> findBySection(String section);
}