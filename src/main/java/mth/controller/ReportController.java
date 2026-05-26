package mth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mth.services.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

	@Autowired
	ReportService reportService;

	@GetMapping("/dashboard")
	public Object getDashboardSummary() {
		return reportService.getDashboardSummary();
	}

	@GetMapping("/student/{studentId}")
	public Object getStudentReport(@PathVariable Long studentId) {
		return reportService.getStudentReport(studentId);
	}

	@GetMapping("/course/{courseId}")
	public Object getCourseReport(@PathVariable Long courseId) {
		return reportService.getCourseReport(courseId);
	}

	@GetMapping("/all-students")
	public Object getAllStudentsReport() {
		return reportService.getAllStudentsReport();
	}
}
