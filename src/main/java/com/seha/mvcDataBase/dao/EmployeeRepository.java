package com.seha.mvcDataBase.dao;

import com.seha.mvcDataBase.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
