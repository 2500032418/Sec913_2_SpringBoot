package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Student;
import mth.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	StudentRepository studentRepository;

	public Object getAllStudents() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Student> students = studentRepository.findAll();
			response.put("code", 200);
			response.put("data", students);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getStudentById(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			Student student = studentRepository.findById(id).orElse(null);
			if (student != null) {
				response.put("code", 200);
				response.put("data", student);
			} else {
				response.put("code", 404);
				response.put("message", "Student not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object createStudent(Student student) {
		Map<String, Object> response = new HashMap<>();
		try {
			student.setStatus(1); // Active by default
			Student saved = studentRepository.save(student);
			response.put("code", 200);
			response.put("data", saved);
			response.put("message", "Student created successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object updateStudent(Long id, Student student) {
		Map<String, Object> response = new HashMap<>();
		try {
			Student existing = studentRepository.findById(id).orElse(null);
			if (existing != null) {
				existing.setFirstName(student.getFirstName());
				existing.setLastName(student.getLastName());
				existing.setEmail(student.getEmail());
				existing.setPhone(student.getPhone());
				existing.setAddress(student.getAddress());
				existing.setDateOfBirth(student.getDateOfBirth());
				existing.setDepartment(student.getDepartment());
				existing.setStatus(student.getStatus());
				Student saved = studentRepository.save(existing);
				response.put("code", 200);
				response.put("data", saved);
				response.put("message", "Student updated successfully");
			} else {
				response.put("code", 404);
				response.put("message", "Student not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object deleteStudent(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			studentRepository.deleteById(id);
			response.put("code", 200);
			response.put("message", "Student deleted successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object searchStudents(String keyword) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Student> students = studentRepository.search(keyword);
			response.put("code", 200);
			response.put("data", students);
			response.put("count", students.size());
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getStudentsByDepartment(Long departmentId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Student> students = studentRepository.findByDepartmentId(departmentId);
			response.put("code", 200);
			response.put("data", students);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
