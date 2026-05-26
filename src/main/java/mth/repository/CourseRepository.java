package mth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mth.models.Course;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

	List<Course> findByDepartmentId(Long departmentId);

	@Query("SELECT c FROM Course c WHERE " +
			"LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
			"LOWER(c.code) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Course> search(@Param("keyword") String keyword);
}
