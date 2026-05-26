package mth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mth.models.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
