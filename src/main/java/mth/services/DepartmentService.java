package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Department;
import mth.repository.DepartmentRepository;

@Service
public class DepartmentService {

	@Autowired
	DepartmentRepository departmentRepository;

	public Object getAllDepartments() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Department> departments = departmentRepository.findAll();
			response.put("code", 200);
			response.put("data", departments);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getDepartmentById(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			Department dept = departmentRepository.findById(id).orElse(null);
			if (dept != null) {
				response.put("code", 200);
				response.put("data", dept);
			} else {
				response.put("code", 404);
				response.put("message", "Department not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object createDepartment(Department department) {
		Map<String, Object> response = new HashMap<>();
		try {
			Department saved = departmentRepository.save(department);
			response.put("code", 200);
			response.put("data", saved);
			response.put("message", "Department created successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object updateDepartment(Long id, Department department) {
		Map<String, Object> response = new HashMap<>();
		try {
			Department existing = departmentRepository.findById(id).orElse(null);
			if (existing != null) {
				existing.setName(department.getName());
				existing.setCode(department.getCode());
				existing.setDescription(department.getDescription());
				Department saved = departmentRepository.save(existing);
				response.put("code", 200);
				response.put("data", saved);
				response.put("message", "Department updated successfully");
			} else {
				response.put("code", 404);
				response.put("message", "Department not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object deleteDepartment(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			departmentRepository.deleteById(id);
			response.put("code", 200);
			response.put("message", "Department deleted successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
