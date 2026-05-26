package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Course;
import mth.models.Student;
import mth.repository.AttendanceRepository;
import mth.repository.CourseRepository;
import mth.repository.EnrollmentRepository;
import mth.repository.GradeRepository;
import mth.repository.StudentRepository;

@Service
public class ReportService {

	@Autowired
	StudentRepository studentRepository;

	@Autowired
	CourseRepository courseRepository;

	@Autowired
	EnrollmentRepository enrollmentRepository;

	@Autowired
	GradeRepository gradeRepository;

	@Autowired
	AttendanceRepository attendanceRepository;

	public Object getDashboardSummary() {
		Map<String, Object> response = new HashMap<>();
		try {
			Map<String, Object> summary = new HashMap<>();

			// Student counts
			long totalStudents = studentRepository.count();
			long activeStudents = studentRepository.countActiveStudents();

			// Course count
			long totalCourses = courseRepository.count();

			// Enrollment count
			long totalEnrollments = enrollmentRepository.count();

			// Top performing students
			List<Object[]> topStudents = gradeRepository.getTopPerformingStudents();

			summary.put("totalStudents", totalStudents);
			summary.put("activeStudents", activeStudents);
			summary.put("totalCourses", totalCourses);
			summary.put("totalEnrollments", totalEnrollments);
			summary.put("topStudents", topStudents);

			response.put("code", 200);
			response.put("data", summary);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getStudentReport(Long studentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			Student student = studentRepository.findById(studentId).orElse(null);
			if (student == null) {
				response.put("code", 404);
				response.put("message", "Student not found");
				return response;
			}

			Map<String, Object> report = new HashMap<>();
			report.put("student", student);

			// Attendance summary
			long present = attendanceRepository.countPresentByStudent(studentId);
			long total = attendanceRepository.countTotalByStudent(studentId);
			double attendancePct = total > 0 ? (present * 100.0 / total) : 0;
			Map<String, Object> attSummary = new HashMap<>();
			attSummary.put("total", total);
			attSummary.put("present", present);
			attSummary.put("absent", total - present);
			attSummary.put("percentage", Math.round(attendancePct * 100.0) / 100.0);
			report.put("attendance", attSummary);

			// Performance summary
			Double avgPct = gradeRepository.getAveragePercentageByStudent(studentId);
			double gpa = 0;
			if (avgPct != null) {
				if (avgPct >= 90) gpa = 4.0;
				else if (avgPct >= 80) gpa = 3.0;
				else if (avgPct >= 70) gpa = 2.0;
				else if (avgPct >= 60) gpa = 1.0;
			}
			Map<String, Object> perfSummary = new HashMap<>();
			perfSummary.put("averagePercentage", avgPct != null ? Math.round(avgPct * 100.0) / 100.0 : 0);
			perfSummary.put("gpa", gpa);
			report.put("performance", perfSummary);

			// Enrolled courses count
			long enrolledCourses = enrollmentRepository.findByStudentId(studentId).size();
			report.put("enrolledCourses", enrolledCourses);

			response.put("code", 200);
			response.put("data", report);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getAllStudentsReport() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Student> allStudents = studentRepository.findAll();
			List<Map<String, Object>> studentReports = new java.util.ArrayList<>();

			for(Student student : allStudents) {
				Map<String, Object> report = new HashMap<>();
				report.put("student", student);

				long present = attendanceRepository.countPresentByStudent(student.getId());
				long total = attendanceRepository.countTotalByStudent(student.getId());
				double attendancePct = total > 0 ? (present * 100.0 / total) : 0;
				Map<String, Object> attSummary = new HashMap<>();
				attSummary.put("total", total);
				attSummary.put("present", present);
				attSummary.put("absent", total - present);
				attSummary.put("percentage", Math.round(attendancePct * 100.0) / 100.0);
				report.put("attendance", attSummary);

				Double avgPct = gradeRepository.getAveragePercentageByStudent(student.getId());
				double gpa = 0;
				if(avgPct != null) {
					if(avgPct >= 90) gpa = 4.0;
					else if(avgPct >= 80) gpa = 3.0;
					else if(avgPct >= 70) gpa = 2.0;
					else if(avgPct >= 60) gpa = 1.0;
				}
				Map<String, Object> perfSummary = new HashMap<>();
				perfSummary.put("averagePercentage", avgPct != null ? Math.round(avgPct * 100.0) / 100.0 : 0);
				perfSummary.put("gpa", gpa);
				report.put("performance", perfSummary);

				long enrolledCourses = enrollmentRepository.findByStudentId(student.getId()).size();
				report.put("enrolledCourses", enrolledCourses);

				studentReports.add(report);
			}

			response.put("code", 200);
			response.put("data", studentReports);
			response.put("count", studentReports.size());
		} catch(Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getCourseReport(Long courseId) {
		Map<String, Object> response = new HashMap<>();
		try {
			Course course = courseRepository.findById(courseId).orElse(null);
			if (course == null) {
				response.put("code", 404);
				response.put("message", "Course not found");
				return response;
			}

			Map<String, Object> report = new HashMap<>();
			report.put("course", course);

			long enrolledCount = enrollmentRepository.countActiveEnrollmentsByCourse(courseId);
			report.put("enrolledStudents", enrolledCount);

			response.put("code", 200);
			response.put("data", report);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
