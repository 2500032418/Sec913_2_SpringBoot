package mth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mth.models.Grade;
import mth.services.GradeService;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

	@Autowired
	GradeService gradeService;

	@GetMapping
	public Object getAllGrades() {
		return gradeService.getAllGrades();
	}

	@GetMapping("/{id}")
	public Object getGradeById(@PathVariable Long id) {
		return gradeService.getGradeById(id);
	}

	@PostMapping
	public Object createGrade(@RequestBody Grade grade) {
		return gradeService.createGrade(grade);
	}

	@PutMapping("/{id}")
	public Object updateGrade(@PathVariable Long id, @RequestBody Grade grade) {
		return gradeService.updateGrade(id, grade);
	}

	@DeleteMapping("/{id}")
	public Object deleteGrade(@PathVariable Long id) {
		return gradeService.deleteGrade(id);
	}

	@GetMapping("/student/{studentId}")
	public Object getGradesByStudent(@PathVariable Long studentId) {
		return gradeService.getGradesByStudent(studentId);
	}

	@GetMapping("/course/{courseId}")
	public Object getGradesByCourse(@PathVariable Long courseId) {
		return gradeService.getGradesByCourse(courseId);
	}

	@GetMapping("/enrollment/{enrollmentId}")
	public Object getGradesByEnrollment(@PathVariable Long enrollmentId) {
		return gradeService.getGradesByEnrollment(enrollmentId);
	}

	@GetMapping("/student/{studentId}/summary")
	public Object getStudentPerformanceSummary(@PathVariable Long studentId) {
		return gradeService.getStudentPerformanceSummary(studentId);
	}
}
