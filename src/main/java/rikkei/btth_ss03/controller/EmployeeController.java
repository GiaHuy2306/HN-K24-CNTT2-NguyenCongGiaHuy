package rikkei.btth_ss03.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import rikkei.btth_ss03.model.Employee;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @GetMapping
    public String showEmployee(Model model){
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "John", "IT", 9000));
        list.add(new Employee(2, "Jane", "HR", 20000));
        list.add(new Employee(3, "Jack", "Marketing", 30000));

        model.addAttribute("list", list);
        return "employee-list";
    }
}
