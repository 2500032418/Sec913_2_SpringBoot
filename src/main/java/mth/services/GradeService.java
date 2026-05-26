package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Enrollment;
import mth.models.Grade;
import mth.repository.EnrollmentRepository;
import mth.repository.GradeRepository;

@Service
public class GradeService {

	@Autowired
	GradeRepository gradeRepository;

	@Autowired
	EnrollmentRepository enrollmentRepository;

	public Object getAllGrades() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Grade> grades = gradeRepository.findAll();
			response.put("code", 200);
			response.put("data", grades);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getGradeById(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			Grade grade = gradeRepository.findById(id).orElse(null);
			if (grade != null) {
				response.put("code", 200);
				response.put("data", grade);
			} else {
				response.put("code", 404);
				response.put("message", "Grade not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object createGrade(Grade grade) {
		Map<String, Object> response = new HashMap<>();
		try {
			// Auto-calculate letter grade
			double pct = grade.getPercentage();
			if (pct >= 90) grade.setGrade("A");
			else if (pct >= 80) grade.setGrade("B");
			else if (pct >= 70) grade.setGrade("C");
			else if (pct >= 60) grade.setGrade("D");
			else grade.setGrade("F");

			Grade saved = gradeRepository.save(grade);
			response.put("code", 200);
			response.put("data", saved);
			response.put("message", "Grade recorded successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object updateGrade(Long id, Grade grade) {
		Map<String, Object> response = new HashMap<>();
		try {
			Grade existing = gradeRepository.findById(id).orElse(null);
			if (existing != null) {
				existing.setScore(grade.getScore());
				existing.setTotalScore(grade.getTotalScore());
				existing.setExamType(grade.getExamType());
				existing.setRemarks(grade.getRemarks());

				// Recalculate grade
				double pct = existing.getPercentage();
				if (pct >= 90) existing.setGrade("A");
				else if (pct >= 80) existing.setGrade("B");
				else if (pct >= 70) existing.setGrade("C");
				else if (pct >= 60) existing.setGrade("D");
				else existing.setGrade("F");

				Grade saved = gradeRepository.save(existing);
				response.put("code", 200);
				response.put("data", saved);
				response.put("message", "Grade updated successfully");
			} else {
				response.put("code", 404);
				response.put("message", "Grade not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object deleteGrade(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			gradeRepository.deleteById(id);
			response.put("code", 200);
			response.put("message", "Grade deleted successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getGradesByStudent(Long studentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Grade> grades = gradeRepository.findByEnrollmentStudentId(studentId);
			response.put("code", 200);
			response.put("data", grades);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getGradesByCourse(Long courseId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Grade> grades = gradeRepository.findByCourseId(courseId);
			response.put("code", 200);
			response.put("data", grades);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getGradesByEnrollment(Long enrollmentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Grade> grades = gradeRepository.findByEnrollmentId(enrollmentId);
			response.put("code", 200);
			response.put("data", grades);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getStudentPerformanceSummary(Long studentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			Double avgPct = gradeRepository.getAveragePercentageByStudent(studentId);
			List<Grade> allGrades = gradeRepository.findByEnrollmentStudentId(studentId);

			// Calculate GPA (4.0 scale)
			double gpa = 0;
			if (avgPct != null) {
				if (avgPct >= 90) gpa = 4.0;
				else if (avgPct >= 80) gpa = 3.0;
				else if (avgPct >= 70) gpa = 2.0;
				else if (avgPct >= 60) gpa = 1.0;
			}

			Map<String, Object> summary = new HashMap<>();
			summary.put("averagePercentage", avgPct != null ? Math.round(avgPct * 100.0) / 100.0 : 0);
			summary.put("gpa", gpa);
			summary.put("totalGrades", allGrades.size());
			summary.put("grades", allGrades);

			response.put("code", 200);
			response.put("data", summary);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
