package com.demo.service;

import java.util.List;
import java.util.Optional;

import com.demo.model.Student;

public interface StudentService {
	List<Student> findAll();

	Student save(Student s);

	Student findByName(String name);

	List<Student> findAllDescList();

	void deleteById(Integer id);

	Optional<Student> findById(Integer id);

	List<Student> findByPercentage(Double percentage);

	List<Student> findByCity(String city);

	List<Student> findByPercentageLessThan(Double percentage);

	List<Student> findByPercentageBetween(double low, double high);

	List<Student> findByNameStartsWith(String name);

	List<Student> findByNameEndsWith(String name);

	List<Student> findByNameContains(String name);

	Student findByIdAndName(Integer id, String name);

	List<Student> findByIdOrName(Integer id, String name);

	List<Student> findByIdIsNotLessThan(Integer id);

	List<Student> findByNotIdBetween(int low, int high);

	List<Student> findStudentByPercentageLessThan(Double percentage);

	List<Student> findStudentByPercentageNotLessThan(Double percentage);

	List<Student> findStudentByIdBetween(int low, int high);

	List<Student> findStudentByNotIdBetween(int low, int high);

	// List<Student> searchByAny(String value);

	List<Student> findByAny(String value);
}
