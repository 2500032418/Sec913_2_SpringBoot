package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Course;
import mth.repository.CourseRepository;

@Service
public class CourseService {

	@Autowired
	CourseRepository courseRepository;

	public Object getAllCourses() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Course> courses = courseRepository.findAll();
			response.put("code", 200);
			response.put("data", courses);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getCourseById(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			Course course = courseRepository.findById(id).orElse(null);
			if (course != null) {
				response.put("code", 200);
				response.put("data", course);
			} else {
				response.put("code", 404);
				response.put("message", "Course not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object createCourse(Course course) {
		Map<String, Object> response = new HashMap<>();
		try {
			Course saved = courseRepository.save(course);
			response.put("code", 200);
			response.put("data", saved);
			response.put("message", "Course created successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object updateCourse(Long id, Course course) {
		Map<String, Object> response = new HashMap<>();
		try {
			Course existing = courseRepository.findById(id).orElse(null);
			if (existing != null) {
				existing.setName(course.getName());
				existing.setCode(course.getCode());
				existing.setDescription(course.getDescription());
				existing.setCredits(course.getCredits());
				existing.setDepartment(course.getDepartment());
				Course saved = courseRepository.save(existing);
				response.put("code", 200);
				response.put("data", saved);
				response.put("message", "Course updated successfully");
			} else {
				response.put("code", 404);
				response.put("message", "Course not found");
			}
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object deleteCourse(Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			courseRepository.deleteById(id);
			response.put("code", 200);
			response.put("message", "Course deleted successfully");
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object searchCourses(String keyword) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Course> courses = courseRepository.search(keyword);
			response.put("code", 200);
			response.put("data", courses);
		} catch (Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
