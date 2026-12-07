package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.model.Student;
import com.demo.repository.StudentDAO;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentDAO sd;

	public List<Student> findAll() {
		return sd.findAll();
	}

	public Student save(Student s) {
		return sd.save(s);
	}

	public Student findByName(String name) {
		return sd.findByName(name);
	}

	public List<Student> findAllDescList() {
		return sd.findAllDescList();
	}

	public void deleteById(Integer id) {
		sd.deleteById(id);
	}

	public Optional<Student> findById(Integer id) {
		return sd.findById(id);
	}

	public List<Student> findByPercentage(Double percentage) {
		return sd.findByPercentage(percentage);
	}

	public List<Student> findByCity(String city) {
		return sd.findByCity(city);
	}

	public List<Student> findByPercentageLessThan(Double percentage) {
		return sd.findByPercentageLessThan(percentage);
	}

	public List<Student> findByPercentageBetween(double low, double high) {
		return sd.findByPercentageBetween(low, high);
	}

	public List<Student> findByNameStartsWith(String name) {
		return sd.findByNameStartsWith(name);
	}

	public List<Student> findByNameEndsWith(String name) {
		return sd.findByNameEndsWith(name);

	}

	public List<Student> findByNameContains(String name) {
		return sd.findByNameContains(name);
	}

	public Student findByIdAndName(Integer id, String name) {
		return sd.findByIdAndName(id, name);
	}

	public List<Student> findByIdOrName(Integer id, String name) {
		return sd.findByIdOrName(id, name);
	}

	public List<Student> findByIdIsNotLessThan(Integer id) {
		return sd.findByIdIsNotLessThan(id);
	}

	public List<Student> findByNotIdBetween(int low, int high) {
		return sd.findByNotIdBetween(low, high);
	}

	public List<Student> findStudentByPercentageLessThan(Double percentage) {
		return sd.findStudentByPercentageLessThan(percentage);
	}

	public List<Student> findStudentByPercentageNotLessThan(Double percentage) {
		return sd.findStudentByPercentageNotLessThan(percentage);
	}

	public List<Student> findStudentByIdBetween(int low, int high) {
		return sd.findStudentByIdBetween(low, high);
	}

	public List<Student> findStudentByNotIdBetween(int low, int high) {
		return sd.findStudentByNotIdBetween(low, high);
	}

	/*
	 * public List<Student> searchByAny(String value) { return
	 * sd.searchByAny(value); }
	 */

	public List<Student> findByAny(String value) {
		return sd.findByAny(value);
	}

}
