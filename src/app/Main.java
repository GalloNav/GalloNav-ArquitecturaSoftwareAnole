
package app;

import controller.GenerateCertificateController;
import memory.InMemoryEnrollmentRepository;
import memory.InMemoryStudentRepository;
import repository.EnrollmentRepository;
import repository.StudentRepository;
import service.CertificateService;
import service.StudentService;
import view.ConsoleView;

public class Main {

   
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        StudentRepository studentRepo = new InMemoryStudentRepository();
        EnrollmentRepository enrollRepo = new InMemoryEnrollmentRepository();
        StudentService studentService = new StudentService(studentRepo, enrollRepo);
        CertificateService certificateService = new CertificateService(enrollRepo);

        GenerateCertificateController controller =
            new GenerateCertificateController(view, studentService, certificateService);

        controller.run();
    }
    
}
