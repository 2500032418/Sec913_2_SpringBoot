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

import mth.models.Student;
import mth.services.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired
	StudentService studentService;

	@GetMapping
	public Object getAllStudents() {
		return studentService.getAllStudents();
	}

	@GetMapping("/{id}")
	public Object getStudentById(@PathVariable Long id) {
		return studentService.getStudentById(id);
	}

	@PostMapping
	public Object createStudent(@RequestBody Student student) {
		return studentService.createStudent(student);
	}

	@PutMapping("/{id}")
	public Object updateStudent(@PathVariable Long id, @RequestBody Student student) {
		return studentService.updateStudent(id, student);
	}

	@DeleteMapping("/{id}")
	public Object deleteStudent(@PathVariable Long id) {
		return studentService.deleteStudent(id);
	}

	@GetMapping("/search")
	public Object searchStudents(@RequestParam String q) {
		return studentService.searchStudents(q);
	}

	@GetMapping("/department/{departmentId}")
	public Object getStudentsByDepartment(@PathVariable Long departmentId) {
		return studentService.getStudentsByDepartment(departmentId);
	}
}
