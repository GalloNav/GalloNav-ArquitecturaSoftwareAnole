package repository;
import java.util.List;
import domain.Student;

public interface StudentRepository {
    List<Student> findByIdPrefix(String prefix);
    Student findById(String id);
}
