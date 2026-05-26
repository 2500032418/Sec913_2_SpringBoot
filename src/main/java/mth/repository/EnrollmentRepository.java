package mth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mth.models.Enrollment;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

	List<Enrollment> findByStudentId(Long studentId);

	List<Enrollment> findByCourseId(Long courseId);

	List<Enrollment> findByStudentIdAndStatus(Long studentId, int status);

	@Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course.id = :courseId AND e.status = 1")
	long countActiveEnrollmentsByCourse(@Param("courseId") Long courseId);

	@Query("SELECT e FROM Enrollment e WHERE e.student.id = :studentId AND e.course.id = :courseId")
	Optional<Enrollment> findByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
}
