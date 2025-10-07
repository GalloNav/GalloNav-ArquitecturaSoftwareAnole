
package domain;


public class EnrollmentInfo {
    private final int semester;
    private final int subjects;
    private final String status;

    public EnrollmentInfo(int semester, int subjects, String status) {
        this.semester = semester;
        this.subjects = subjects;
        this.status = status;
    }
    public int getSemester() { 
        return semester; 
    }
    public int getSubjects() { 
        return subjects; 
    }
    public String getStatus() { 
        return status; 
    }

    @Override public String toString() {
        return "Semestre: " + semester + ", Materias: " + subjects + ", Estatus: " + status;
    }
}
