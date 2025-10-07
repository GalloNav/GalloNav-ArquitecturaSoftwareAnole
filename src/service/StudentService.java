
package service;

import domain.EnrollmentInfo;
import domain.Student;
import java.util.List;
import repository.EnrollmentRepository;
import repository.StudentRepository;


public class StudentService {
    private final StudentRepository studentRepo;
    private final EnrollmentRepository enrollRepo;

    public StudentService(StudentRepository studentRepo, EnrollmentRepository enrollRepo) {
        this.studentRepo = studentRepo;
        this.enrollRepo = enrollRepo;
    }
    
    public List<Student> searchByPrefix(String prefix) {
        return studentRepo.findByIdPrefix(prefix);
    }

    public EnrollmentInfo confirmData(String studentId) {
        return enrollRepo.getEnrollmentInfo(studentId);
    }

    public Student getById(String id) {
        return studentRepo.findById(id);
    }
}
