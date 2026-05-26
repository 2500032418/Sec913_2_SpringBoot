package mth.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Attendance;
import mth.models.Course;
import mth.models.Enrollment;
import mth.models.Grade;
import mth.models.Student;
import mth.repository.AttendanceRepository;
import mth.repository.CourseRepository;
import mth.repository.EnrollmentRepository;
import mth.repository.GradeRepository;
import mth.repository.StudentRepository;

@Service
public class SearchService {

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

	/**
	 * Contextual search across all entities.
	 * Returns intelligent insights based on the search query.
	 */
	public Object contextualSearch(String query) {
		Map<String, Object> response = new HashMap<>();
		try {
			String keyword = query.toLowerCase().trim();
			Map<String, Object> results = new HashMap<>();
			List<Map<String, Object>> insights = new ArrayList<>();

			// 1. Search Students
			List<Student> students = studentRepository.search(keyword);
			results.put("students", students);

			// 2. Search Courses
			List<Course> courses = courseRepository.search(keyword);
			results.put("courses", courses);

			// 3. Generate intelligent insights
			// Insight: Students with low attendance
			if (keyword.contains("attendance") || keyword.contains("absent") || keyword.contains("low")) {
				List<Student> allStudents = studentRepository.findAll();
				List<Map<String, Object>> lowAttendance = new ArrayList<>();
				for (Student s : allStudents) {
					long total = attendanceRepository.countTotalByStudent(s.getId());
					long present = attendanceRepository.countPresentByStudent(s.getId());
					if (total > 0) {
						double pct = (present * 100.0 / total);
						if (pct < 75) {
							Map<String, Object> entry = new HashMap<>();
							entry.put("student", s);
							entry.put("attendancePercentage", Math.round(pct * 100.0) / 100.0);
							entry.put("insight", "Low attendance - needs attention");
							lowAttendance.add(entry);
						}
					}
				}
				insights.add(Map.of("type", "attendance_warning", "title", "Students with Low Attendance",
						"data", lowAttendance));
			}

			// Insight: Top performers
			if (keyword.contains("top") || keyword.contains("perform") || keyword.contains("best")
					|| keyword.contains("rank") || keyword.contains("highest")) {
				List<Object[]> topStudents = gradeRepository.getTopPerformingStudents();
				List<Map<String, Object>> topList = new ArrayList<>();
				for (int i = 0; i < Math.min(topStudents.size(), 10); i++) {
					Object[] row = topStudents.get(i);
					Long sid = (Long) row[0];
					Double avg = (Double) row[1];
					Student s = studentRepository.findById(sid).orElse(null);
					if (s != null) {
						Map<String, Object> entry = new HashMap<>();
						entry.put("student", s);
						entry.put("averagePercentage", Math.round(avg * 100.0) / 100.0);
						entry.put("rank", i + 1);
						topList.add(entry);
					}
				}
				insights.add(Map.of("type", "top_performers", "title", "Top Performing Students",
						"data", topList));
			}

			// Insight: Course enrollment stats
			if (keyword.contains("course") || keyword.contains("enroll") || keyword.contains("popular")) {
				List<Course> allCourses = courseRepository.findAll();
				List<Map<String, Object>> courseStats = new ArrayList<>();
				for (Course c : allCourses) {
					long count = enrollmentRepository.countActiveEnrollmentsByCourse(c.getId());
					Map<String, Object> entry = new HashMap<>();
					entry.put("course", c);
					entry.put("enrolledStudents", count);
					courseStats.add(entry);
				}
				insights.add(Map.of("type", "course_stats", "title", "Course Enrollment Statistics",
						"data", courseStats));
			}

			// Insight: Student performance overview
			if (keyword.contains("grade") || keyword.contains("score") || keyword.contains("gpa")
					|| keyword.contains("performance") || keyword.contains("academic")) {
				List<Student> allStudents = studentRepository.findByStatus(1);
				List<Map<String, Object>> perfList = new ArrayList<>();
				for (Student s : allStudents) {
					Double avg = gradeRepository.getAveragePercentageByStudent(s.getId());
					if (avg != null) {
						Map<String, Object> entry = new HashMap<>();
						entry.put("student", s);
						entry.put("averagePercentage", Math.round(avg * 100.0) / 100.0);
						perfList.add(entry);
					}
				}
				insights.add(Map.of("type", "performance_overview", "title", "Student Performance Overview",
						"data", perfList));
			}

			// Insight: General stats
			if (keyword.contains("summary") || keyword.contains("total") || keyword.contains("count")
					|| keyword.contains("stat") || keyword.contains("overview")) {
				Map<String, Object> stats = new HashMap<>();
				stats.put("totalStudents", studentRepository.count());
				stats.put("activeStudents", studentRepository.countActiveStudents());
				stats.put("totalCourses", courseRepository.count());
				stats.put("totalEnrollments", enrollmentRepository.count());
				insights.add(Map.of("type", "summary_stats", "title", "System Overview",
						"data", stats));
			}

			// Default insight if no specific context matched
			if (insights.isEmpty() && !students.isEmpty()) {
				// Show basic student info as insight
				insights.add(Map.of("type", "student_match", "title", "Matching Students",
						"data", students));
			}

			results.put("insights", insights);
			response.put("code", 200);
			response.put("data", results);
			response.put("query", query);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
