
package service;

import domain.EnrollmentInfo;
import domain.Student;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import repository.EnrollmentRepository;


public class CertificateService {
    private final EnrollmentRepository enrollRepo;
    
    public CertificateService(EnrollmentRepository enrollRepo) {
        this.enrollRepo = enrollRepo;
    }
    
    public String generate(Student student) {
        EnrollmentInfo info = enrollRepo.getEnrollmentInfo(student.getId());
        if (info == null) {
            return "No hay datos de inscripción para el alumno " + student.getId();
        }
        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        return """
               ------------------ CONSTANCIA DE ALUMNO INSCRITO ------------------
               Alumno: %s (%s)
               Semestre inscrito: %d
               Materias: %d
               Estatus: %s
               Fecha de emisión: %s
               -------------------------------------------------------------------
               Se hace constar que el alumno mencionado se encuentra inscrito.
               """.formatted(student.getName(), student.getId(),
                             info.getSemester(), info.getSubjects(), info.getStatus(), fecha);
    }
}


