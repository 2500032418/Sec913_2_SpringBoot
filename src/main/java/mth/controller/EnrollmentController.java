package mth.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mth.services.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

	@Autowired
	EnrollmentService enrollmentService;

	@GetMapping
	public Object getAllEnrollments() {
		return enrollmentService.getAllEnrollments();
	}

	@GetMapping("/{id}")
	public Object getEnrollmentById(@PathVariable Long id) {
		return enrollmentService.getEnrollmentById(id);
	}

	@PostMapping
	public Object createEnrollment(@RequestBody Map<String, Object> data) {
		return enrollmentService.createEnrollment(data);
	}

	@PutMapping("/{id}/status")
	public Object updateEnrollmentStatus(@PathVariable Long id, @RequestParam int status) {
		return enrollmentService.updateEnrollmentStatus(id, status);
	}

	@GetMapping("/student/{studentId}")
	public Object getEnrollmentsByStudent(@PathVariable Long studentId) {
		return enrollmentService.getEnrollmentsByStudent(studentId);
	}

	@GetMapping("/course/{courseId}")
	public Object getEnrollmentsByCourse(@PathVariable Long courseId) {
		return enrollmentService.getEnrollmentsByCourse(courseId);
	}

	@DeleteMapping("/{id}")
	public Object deleteEnrollment(@PathVariable Long id) {
		return enrollmentService.deleteEnrollment(id);
	}
}
