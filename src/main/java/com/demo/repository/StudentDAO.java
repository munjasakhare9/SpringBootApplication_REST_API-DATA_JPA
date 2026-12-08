package com.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demo.model.Student;

@Repository
public interface StudentDAO extends JpaRepository<Student, Integer> {
	public List<Student> findAll();

	public Student save(Student s);

	public Student findByName(String name);

	@Query(value = "from Student order by id desc")
	public List<Student> findAllDescList();

	public void deleteById(Integer id);

	public Optional<Student> findById(Integer id);

	public List<Student> findByPercentage(Double percentage);

	public List<Student> findByCity(String city);

	public List<Student> findByPercentageLessThan(Double percentage);

	public List<Student> findByPercentageBetween(double low, double high);

	public List<Student> findByNameStartsWith(String name);

	public List<Student> findByNameEndsWith(String name);

	public List<Student> findByNameContains(String name);

	public Student findByIdAndName(Integer id, String name);

	public List<Student> findByIdOrName(Integer id, String name);

	@Query(value = "from Student where not id < :a")
	public List<Student> findByIdIsNotLessThan(@Param("a") Integer id);

	@Query(value = "from Student where not id between :a and :b")
	public List<Student> findByNotIdBetween(@Param("a") int low, @Param("b") int high);

	public List<Student> findStudentByPercentageLessThan(Double percentage);

	@Query(value = "select id, name, city, percentage from student where not percentage < ?1", nativeQuery = true)
	public List<Student> findStudentByPercentageNotLessThan(Double percentage);

	public List<Student> findStudentByIdBetween(int low, int high);

	@Query(value = "select id, name, city, percentage from student where not id between ?1 and ?2", nativeQuery = true)
	public List<Student> findStudentByNotIdBetween(int low, int high);

	/*
	 * @Query(value =
	 * "select id, name, city, percentage from student where cast(id as char) like %?1% or name like %?1% or city like %?1% or cast(percentage as char) like %?1%"
	 * , nativeQuery = true) public List<Student> searchByAny(String value);
	 */

	@Query(value = "SELECT id, name, city, percentage FROM student WHERE CAST(id AS CHAR) LIKE CONCAT('%', ?1, '%') OR name LIKE CONCAT('%', ?1, '%') OR city LIKE CONCAT('%', ?1, '%') OR CAST(percentage AS CHAR) LIKE CONCAT('%', ?1, '%')", nativeQuery = true)
	public List<Student> findByAny(String value);
	
}
