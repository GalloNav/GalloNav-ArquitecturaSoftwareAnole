
package repository;

import domain.EnrollmentInfo;

public interface EnrollmentRepository {
    EnrollmentInfo getEnrollmentInfo(String studentId);
}
