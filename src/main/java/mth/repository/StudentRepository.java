package mth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mth.models.Student;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

	List<Student> findByStatus(int status);

	List<Student> findByDepartmentId(Long departmentId);

	@Query("SELECT s FROM Student s WHERE " +
			"LOWER(s.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
			"LOWER(s.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
			"LOWER(s.studentId) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
			"LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
			"LOWER(s.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Student> search(@Param("keyword") String keyword);

	@Query("SELECT COUNT(s) FROM Student s WHERE s.status = 1")
	long countActiveStudents();

	Student findByEmail(String email);
}
