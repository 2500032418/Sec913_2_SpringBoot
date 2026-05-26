package mth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mth.models.Grade;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {

	List<Grade> findByEnrollmentId(Long enrollmentId);

	List<Grade> findByEnrollmentStudentId(Long studentId);

	@Query("SELECT AVG(g.score * 100.0 / g.totalScore) FROM Grade g WHERE g.enrollment.student.id = :studentId")
	Double getAveragePercentageByStudent(@Param("studentId") Long studentId);

	@Query("SELECT g FROM Grade g WHERE g.enrollment.course.id = :courseId")
	List<Grade> findByCourseId(@Param("courseId") Long courseId);

	@Query("SELECT g.enrollment.student.id, AVG(g.score * 100.0 / g.totalScore) as avgPct " +
			"FROM Grade g GROUP BY g.enrollment.student.id ORDER BY avgPct DESC")
	List<Object[]> getTopPerformingStudents();
}
