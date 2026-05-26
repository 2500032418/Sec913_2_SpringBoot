package mth.controller;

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

import mth.models.Course;
import mth.services.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

	@Autowired
	CourseService courseService;

	@GetMapping
	public Object getAllCourses() {
		return courseService.getAllCourses();
	}

	@GetMapping("/{id}")
	public Object getCourseById(@PathVariable Long id) {
		return courseService.getCourseById(id);
	}

	@PostMapping
	public Object createCourse(@RequestBody Course course) {
		return courseService.createCourse(course);
	}

	@PutMapping("/{id}")
	public Object updateCourse(@PathVariable Long id, @RequestBody Course course) {
		return courseService.updateCourse(id, course);
	}

	@DeleteMapping("/{id}")
	public Object deleteCourse(@PathVariable Long id) {
		return courseService.deleteCourse(id);
	}

	@GetMapping("/search")
	public Object searchCourses(@RequestParam String q) {
		return courseService.searchCourses(q);
	}
}
