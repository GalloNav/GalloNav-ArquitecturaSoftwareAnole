
package memory;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import domain.Student;
import java.util.List;
import repository.StudentRepository;

public class InMemoryStudentRepository implements StudentRepository {
    private final List<Student> students = new ArrayList<>();
    
    public InMemoryStudentRepository() {
        // Datos de prueba
        students.add(new Student("A01023", "Ana Ruiz"));
        students.add(new Student("A01877", "Alan Soto"));
        students.add(new Student("B02011", "Brenda López"));
        students.add(new Student("A01700", "Andrea Pérez"));
        students.add(new Student("C03005", "Carlos Díaz"));
    }


    @Override
    public List<Student> findByIdPrefix(String prefix) {
        String p = prefix == null ? "" : prefix.trim().toUpperCase();
        return students.stream()
                .filter(s -> s.getId().toUpperCase().startsWith(p))
                .collect(Collectors.toList());
    }

    @Override
    public Student findById(String id) {
        return students.stream()
                .filter(s -> s.getId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }
    
}
