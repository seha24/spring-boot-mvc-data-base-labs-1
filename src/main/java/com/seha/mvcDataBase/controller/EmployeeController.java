package com.seha.mvcDataBase.controller;

import com.seha.mvcDataBase.entity.Employee;
import com.seha.mvcDataBase.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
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

    //endpoint: /showFormForAdd
    @GetMapping("/showFormForAdd")
    public String showForm(Model model){

        //create model attribute to bind Form data
        model.addAttribute("aN_employee", new Employee());

        return "employees/employee-form";
    }


    //endpoint: /save   [Post]
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("aN_employee") Employee anEmployee){

        //save employee
        //System.out.println(anEmployee);
        employeeService.save(anEmployee);

        return "redirect:/employees/list";
    }


}
