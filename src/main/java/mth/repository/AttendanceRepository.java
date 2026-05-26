package mth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mth.models.Attendance;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

	List<Attendance> findByStudentId(Long studentId);

	List<Attendance> findByCourseId(Long courseId);

	List<Attendance> findByStudentIdAndCourseId(Long studentId, Long courseId);

	List<Attendance> findByDateBetween(LocalDate start, LocalDate end);

	@Query("SELECT COUNT(a) FROM Attendance a WHERE a.student.id = :studentId AND a.course.id = :courseId AND a.status = 1")
	long countPresentByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

	@Query("SELECT COUNT(a) FROM Attendance a WHERE a.student.id = :studentId AND a.course.id = :courseId")
	long countTotalByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

	@Query("SELECT COUNT(a) FROM Attendance a WHERE a.student.id = :studentId AND a.status = 1")
	long countPresentByStudent(@Param("studentId") Long studentId);

	@Query("SELECT COUNT(a) FROM Attendance a WHERE a.student.id = :studentId")
	long countTotalByStudent(@Param("studentId") Long studentId);

	@Query("SELECT a FROM Attendance a WHERE a.date = :date")
	List<Attendance> findByDate(@Param("date") LocalDate date);
}
