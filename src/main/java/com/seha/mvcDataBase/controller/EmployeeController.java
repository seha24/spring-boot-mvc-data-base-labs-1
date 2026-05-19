package com.seha.mvcDataBase.controller;

import com.seha.mvcDataBase.entity.Employee;
import com.seha.mvcDataBase.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    //constructor injection
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    //endpoint: /list
    @GetMapping("/list")
    public String listEmployees(Model model){

        //get employees from db
        List<Employee> employeesList = employeeService.findAll();
        //  System.out.println(employeesList);

        //added it to the model
        model.addAttribute("aN_employeesList", employeesList);

        return "employees/list-employees";
    }

}
