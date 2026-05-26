package mth.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mth.services.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

	@Autowired
	AttendanceService attendanceService;

	@GetMapping
	public Object getAllAttendance() {
		return attendanceService.getAllAttendance();
	}

	@GetMapping("/{id}")
	public Object getAttendanceById(@PathVariable Long id) {
		return attendanceService.getAttendanceById(id);
	}

	@PostMapping
	public Object createAttendance(@RequestBody Map<String, Object> data) {
		return attendanceService.createAttendance(data);
	}

	@PostMapping("/bulk")
	public Object createBulkAttendance(@RequestBody List<Map<String, Object>> records) {
		return attendanceService.createBulkAttendance(records);
	}

	@PutMapping("/{id}")
	public Object updateAttendance(@PathVariable Long id, @RequestBody Map<String, Object> data) {
		return attendanceService.updateAttendance(id, data);
	}

	@DeleteMapping("/{id}")
	public Object deleteAttendance(@PathVariable Long id) {
		return attendanceService.deleteAttendance(id);
	}

	@GetMapping("/student/{studentId}")
	public Object getAttendanceByStudent(@PathVariable Long studentId) {
		return attendanceService.getAttendanceByStudent(studentId);
	}

	@GetMapping("/course/{courseId}")
	public Object getAttendanceByCourse(@PathVariable Long courseId) {
		return attendanceService.getAttendanceByCourse(courseId);
	}

	@GetMapping("/student/{studentId}/summary")
	public Object getAttendanceSummary(@PathVariable Long studentId) {
		return attendanceService.getAttendanceSummary(studentId);
	}
}
