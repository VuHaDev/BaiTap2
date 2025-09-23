package com.example.baitap2.Controller;

import com.example.baitap2.Entity.Employee;
import com.example.baitap2.Entity.Department;
import com.example.baitap2.Service.EmployeeService;
import com.example.baitap2.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employees"; // templates/employees.html
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments()); // để chọn phòng ban
        return "employee_form";
    }

    @PostMapping
    public String createEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Employee emp = employeeService.getEmployeeById(id);
        model.addAttribute("employee", emp);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee_form";
    }

    @PostMapping("/{id}/update")
    public String updateEmployee(@PathVariable Integer id, @ModelAttribute Employee employee) {
        employeeService.updateEmployee(id, employee);
        return "redirect:/employees";
    }

    @PostMapping("/{id}/delete")
    public String deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }

    @PostMapping("/{id}/status")
    public String changeStatus(@PathVariable Integer id) {
        employeeService.changeStatus(id);
        return "redirect:/employees";
    }
}
