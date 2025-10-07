
package memory;
import domain.EnrollmentInfo;
import java.util.HashMap;
import java.util.Map;
import repository.EnrollmentRepository;

public class InMemoryEnrollmentRepository implements EnrollmentRepository  {
    private final Map<String, EnrollmentInfo> data = new HashMap<>();
    
    public InMemoryEnrollmentRepository() {
        data.put("A01023", new EnrollmentInfo(3, 5, "Activo"));
        data.put("A01877", new EnrollmentInfo(5, 6, "Activo"));
        data.put("B02011", new EnrollmentInfo(1, 4, "Activo"));
        data.put("A01700", new EnrollmentInfo(2, 5, "Activo"));
        data.put("C03005", new EnrollmentInfo(8, 5, "Activo"));
    }


    @Override
    public EnrollmentInfo getEnrollmentInfo(String studentId) {
                return data.get(studentId);

    }
    
}
