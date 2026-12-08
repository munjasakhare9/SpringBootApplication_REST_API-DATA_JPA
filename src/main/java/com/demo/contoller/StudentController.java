package com.demo.contoller;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Student;
import com.demo.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	private StudentService ss;

	// localhost:9200/1
	@GetMapping("1")
	public List<Student> findAll() {
		return ss.findAll();
	}

	// localhost:9200/2/QJDJKMDLSX
	@GetMapping("/2/{name}")
	public Student findByName(@PathVariable String name) {
		return ss.findByName(name);
	}

	// localhost:9200/save
	@PostMapping("/save")
	public Student save(@RequestBody Student s) {
		return ss.save(s);
	}

	// localhost:9200/3
	@GetMapping("/3")
	public List<Student> findAllDescList() {
		return ss.findAllDescList();
	}

	// localhost:9200/4/1501
	@DeleteMapping("/4/{id}")
	public String deleteById(@PathVariable Integer id) {
		ss.deleteById(id);
		return "Student deleted successfully...";
	}

	// localhost:9200/5/1500
	@GetMapping("/5/{id}")
	public Optional<Student> findById(@PathVariable Integer id) {
		return ss.findById(id);
	}

	// localhost:9200/6/90.6
	@GetMapping("/6/{percentage}")
	public List<Student> findByPercentage(@PathVariable Double percentage) {
		return ss.findByPercentage(percentage);
	}

	// localhost:9200/7/solapur
	@GetMapping("/7/{city}")
	public List<Student> findByCity(@PathVariable String city) {
		return ss.findByCity(city);
	}

	// localhost:9200/8/10
	@GetMapping("/8/{percentage}")
	public List<Student> findByPercentageLessThan(@PathVariable Double percentage) {
		return ss.findByPercentageLessThan(percentage);
	}

	// localhost:9200/9/10/20
	@GetMapping("/9/{low}/{high}")
	public List<Student> findByPercentageBetween(@PathVariable double low, @PathVariable double high) {
		return ss.findByPercentageBetween(low, high);
	}

	// localhost:9200/10/pp
	@GetMapping("/10/{name}")
	public List<Student> findByNameStartsWith(@PathVariable String name) {
		return ss.findByNameStartsWith(name);
	}

	// localhost:9200/11/gg
	@GetMapping("/11/{name}")
	public List<Student> findByNameEndsWith(@PathVariable String name) {
		return ss.findByNameEndsWith(name);
	}

	// localhost:9200/12/dd
	@GetMapping("/12/{name}")
	public List<Student> findByNameContains(@PathVariable String name) {
		return ss.findByNameContains(name);
	}

	// localhost:9200/13/6/CNMDDDXZSU
	@GetMapping("/13/{id}/{name}")
	public Student findByIdAndName(@PathVariable Integer id, @PathVariable String name) {
		return ss.findByIdAndName(id, name);
	}

	// localhost:9200/14/5/CNMDDDXZSU
	@GetMapping("/14/{id}/{name}")
	public List<Student> findByIdOrName(@PathVariable Integer id, @PathVariable String name) {
		return ss.findByIdOrName(id, name);
	}

	// localhost:9200/15/1450
	@GetMapping("/15/{id}")
	public List<Student> findByIdIsNotLessThan(@PathVariable Integer id) {
		return ss.findByIdIsNotLessThan(id);
	}

	// localhost:9200/16/10/1450
	@GetMapping("/16/{low}/{high}")
	public List<Student> findByNotIdBetween(@PathVariable int low, @PathVariable int high) {
		return ss.findByNotIdBetween(low, high);
	}

	// localhost:9200/17/10
	@GetMapping("/17/{percentage}")
	public List<Student> findStudentByPercentageLessThan(@PathVariable Double percentage) {
		return ss.findStudentByPercentageLessThan(percentage);
	}

	// localhost:9200/18/99.80
	@GetMapping("/18/{percentage}")
	public List<Student> findStudentByPercentageNotLessThan(@PathVariable Double percentage) {
		return ss.findStudentByPercentageNotLessThan(percentage);
	}

	// localhost:9200/19/10/15
	@GetMapping("/19/{low}/{high}")
	public List<Student> findStudentByIdBetween(@PathVariable int low, @PathVariable int high) {
		return ss.findStudentByIdBetween(low, high);
	}

	// localhost:9200/20/10/1450
	@GetMapping("/20/{low}/{high}")
	public List<Student> findStudentByNotIdBetween(@PathVariable int low, @PathVariable int high) {
		return ss.findStudentByNotIdBetween(low, high);
	}
	/*
	 * // localhost:9200/21/50 or //localhost:9200/21/rrr
	 * 
	 * @GetMapping("/21/{value}") public List<Student> searchByAny(@PathVariable
	 * String value) { return ss.searchByAny(value); }
	 * 
	 */

	// localhost:9200/22/rrr
	@GetMapping("/22/{value}")
	public List<Student> findByAny(@PathVariable String value) {
		return ss.findByAny(value);
	}

	//localhost:9200/23/solapur/90.6/10/15
	@GetMapping("/23/{city}/{percentage}/{low}/{high}")
	public Map<String, Collection> display(@PathVariable String city, @PathVariable double percentage,
			@PathVariable int low, @PathVariable int high) {
		Map<String, Collection> map = new HashMap<>();
		map.put("city", ss.findByCity(city));
		map.put("percentage", ss.findByPercentage(percentage));
		map.put("findByIdBetween", ss.findByNotIdBetween(low, high));

		return map;

	}

}
