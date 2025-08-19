package com.Employee.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Employee.entity.Employee;

//import jakarta.persistence.NamedQuery;

@Repository
public interface EmployeeRepo extends CrudRepository<Employee, Long> {

	/*
	 * Query approach by method declaration
	 */
	public List<Employee> findByDeptNo(int deptNo);

	public Employee findByempName(String empName);

	/*
	 * Query approach by using @Query annotation 
	 */
	@Query(value = "select a.employee_name from emp a where a.salary >=?1 and a.salary <= ?2", nativeQuery = true)
	List<String> findBysalGreaterThanOrsalLessThan(double sal1, double sal2);

	@Query(value ="select q.empName from Employee q where q.sal >?1 ")
	List<String> findBysalGreaterThan(double sal);

}
