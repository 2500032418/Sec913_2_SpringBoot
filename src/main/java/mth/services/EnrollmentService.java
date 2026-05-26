package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Course;
import mth.models.Enrollment;
import mth.models.Student;
import mth.repository.CourseRepository;
import mth.repository.EnrollmentRepository;
import mth.repository.StudentRepository;

@Service
public class EnrollmentService {

	@Autowired
	EnrollmentRepository enrollmentRepository;

	@Autowired
	StudentRepository studentRepository;

	@Autowired
	CourseRepository courseRepository;

	public Object getAllEnrollments() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Enrollment> enrollments = enrollmentRepository.findAll();
			response.put("code", 200);
			response.put("data", enrollments);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getEnrollmentById(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			Enrollment enrollment = enrollmentRepository.findById(id).orElse(null);
			if (enrollment != null) {
				response.put("code", 200);
				response.put("data", enrollment);
			} else {
				response.put("code", 404);
				response.put("message", "Enrollment not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object createEnrollment(Map<String, Object> data) {
		Map<String, Object> response = new HashMap<>();
		try {
			Long studentId = Long.parseLong(data.get("studentId").toString());
			Long courseId = Long.parseLong(data.get("courseId").toString());

			Student student = studentRepository.findById(studentId).orElse(null);
			Course course = courseRepository.findById(courseId).orElse(null);

			if (student == null) {
				response.put("code", 404);
				response.put("message", "Student not found");
				return response;
			}
			if (course == null) {
				response.put("code", 404);
				response.put("message", "Course not found");
				return response;
			}

			// Check if already enrolled
			var existing = enrollmentRepository.findByStudentAndCourse(studentId, courseId);
			if (existing.isPresent()) {
				response.put("code", 400);
				response.put("message", "Student is already enrolled in this course");
				return response;
			}

			Enrollment enrollment = new Enrollment();
			enrollment.setStudent(student);
			enrollment.setCourse(course);
			enrollment.setEnrollmentDate(java.time.LocalDate.now()); // Set current date
			enrollment.setStatus(1); // Active

			Enrollment saved = enrollmentRepository.save(enrollment);
			response.put("code", 200);
			response.put("data", saved);
			response.put("message", "Enrollment created successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object updateEnrollmentStatus(Long id, int status) {
		Map<String, Object> response = new HashMap<>();
		try {
			Enrollment enrollment = enrollmentRepository.findById(id).orElse(null);
			if (enrollment != null) {
				enrollment.setStatus(status);
				Enrollment saved = enrollmentRepository.save(enrollment);
				response.put("code", 200);
				response.put("data", saved);
				response.put("message", "Enrollment status updated");
			} else {
				response.put("code", 404);
				response.put("message", "Enrollment not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getEnrollmentsByStudent(Long studentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
			response.put("code", 200);
			response.put("data", enrollments);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getEnrollmentsByCourse(Long courseId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
			response.put("code", 200);
			response.put("data", enrollments);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object deleteEnrollment(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			enrollmentRepository.deleteById(id);
			response.put("code", 200);
			response.put("message", "Enrollment deleted successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
