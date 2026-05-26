package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Attendance;
import mth.models.Course;
import mth.models.Student;
import mth.repository.AttendanceRepository;
import mth.repository.CourseRepository;
import mth.repository.StudentRepository;

@Service
public class AttendanceService {

	@Autowired
	AttendanceRepository attendanceRepository;

	@Autowired
	StudentRepository studentRepository;

	@Autowired
	CourseRepository courseRepository;

	public Object getAllAttendance() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Attendance> records = attendanceRepository.findAll();
			response.put("code", 200);
			response.put("data", records);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getAttendanceById(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			Attendance attendance = attendanceRepository.findById(id).orElse(null);
			if (attendance != null) {
				response.put("code", 200);
				response.put("data", attendance);
			} else {
				response.put("code", 404);
				response.put("message", "Attendance record not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object createAttendance(Map<String, Object> data) {
		Map<String, Object> response = new HashMap<>();
		try {
			Long studentId = Long.parseLong(data.get("studentId").toString());
			Long courseId = Long.parseLong(data.get("courseId").toString());
			int status = Integer.parseInt(data.get("status").toString());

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

			Attendance attendance = new Attendance();
			attendance.setStudent(student);
			attendance.setCourse(course);
			attendance.setDate(java.time.LocalDate.now());
			attendance.setStatus(status);

			Attendance saved = attendanceRepository.save(attendance);
			response.put("code", 200);
			response.put("data", saved);
			response.put("message", "Attendance recorded successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object createBulkAttendance(List<Map<String, Object>> records) {
		Map<String, Object> response = new HashMap<>();
		try {
			int saved = 0;
			for(Map<String, Object> data : records) {
				Long studentId = Long.parseLong(data.get("studentId").toString());
				Long courseId = Long.parseLong(data.get("courseId").toString());
				int status = Integer.parseInt(data.get("status").toString());

				Student student = studentRepository.findById(studentId).orElse(null);
				Course course = courseRepository.findById(courseId).orElse(null);
				if(student == null || course == null) continue;

				Attendance attendance = new Attendance();
				attendance.setStudent(student);
				attendance.setCourse(course);
				attendance.setDate(java.time.LocalDate.now());
				attendance.setStatus(status);
				attendanceRepository.save(attendance);
				saved++;
			}
			response.put("code", 200);
			response.put("message", saved + " attendance records saved");
			response.put("count", saved);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object updateAttendance(Long id, Map<String, Object> data) {
		Map<String, Object> response = new HashMap<>();
		try {
			Attendance existing = attendanceRepository.findById(id).orElse(null);
			if (existing != null) {
				if (data.containsKey("status")) {
					existing.setStatus(Integer.parseInt(data.get("status").toString()));
				}
				Attendance saved = attendanceRepository.save(existing);
				response.put("code", 200);
				response.put("data", saved);
				response.put("message", "Attendance updated successfully");
			} else {
				response.put("code", 404);
				response.put("message", "Attendance record not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object deleteAttendance(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			attendanceRepository.deleteById(id);
			response.put("code", 200);
			response.put("message", "Attendance record deleted");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getAttendanceByStudent(Long studentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Attendance> records = attendanceRepository.findByStudentId(studentId);
			response.put("code", 200);
			response.put("data", records);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getAttendanceByCourse(Long courseId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Attendance> records = attendanceRepository.findByCourseId(courseId);
			response.put("code", 200);
			response.put("data", records);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getAttendanceSummary(Long studentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			long present = attendanceRepository.countPresentByStudent(studentId);
			long total = attendanceRepository.countTotalByStudent(studentId);
			double percentage = total > 0 ? (present * 100.0 / total) : 0;

			Map<String, Object> summary = new HashMap<>();
			summary.put("totalClasses", total);
			summary.put("present", present);
			summary.put("absent", total - present);
			summary.put("percentage", Math.round(percentage * 100.0) / 100.0);

			response.put("code", 200);
			response.put("data", summary);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
