
package controller;

import domain.EnrollmentInfo;
import domain.Student;
import java.util.List;
import java.util.stream.Collectors;
import service.CertificateService;
import service.StudentService;
import view.ConsoleView;

public class GenerateCertificateController {
    private final ConsoleView view;
    private final StudentService studentService;
    private final CertificateService certificateService;

    public GenerateCertificateController(ConsoleView view, StudentService studentService,
                                         CertificateService certificateService) {
        this.view = view;
        this.studentService = studentService;
        this.certificateService = certificateService;
    }
    
    public void run() {
        view.println("=== UC-01: Generar Constancia de Alumno Inscrito ===");

        List<Student> matches;
        int index;

        while (true) {
            String prefix = view.readLine("Ingrese prefijo de ID (ej. A01): ");
            matches = studentService.searchByPrefix(prefix);
            if (matches == null || matches.isEmpty()) {
                view.println("No hay coincidencias. Intente de nuevo.");
                continue;
            }
            view.println("Coincidencias:");
            view.showList(matches.stream().map(Student::toString).collect(Collectors.toList()));

            String idxStr = view.readLine("Seleccione índice (o X para reintentar): ");
            if (idxStr.equalsIgnoreCase("X")) continue;

            try {
                index = Integer.parseInt(idxStr);
                if (index < 0 || index >= matches.size()) {
                    view.println("Índice inválido.\n");
                    continue;
                }
            } catch (NumberFormatException ex) {
                view.println("Entrada inválida.\n");
                continue;
            }
            break;
        }

        Student selected = matches.get(index);
        EnrollmentInfo info = studentService.confirmData(selected.getId());
        if (info == null) {
            view.println("El alumno no tiene inscripción activa.");
            return;
        }

        view.println(">> Confirmación de datos:");
        view.println("Alumno: " + selected.getName() + " (" + selected.getId() + ")");
        view.println(info.toString());

        String confirm = view.readLine("¿Generar constancia? (S/N): ");
        if (!confirm.equalsIgnoreCase("S")) {
            view.println("Operación cancelada.");
            return;
        }

        String cert = certificateService.generate(selected);
        view.println("\n" + cert);
    }
}
