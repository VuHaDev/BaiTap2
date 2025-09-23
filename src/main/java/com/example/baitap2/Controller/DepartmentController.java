package com.example.baitap2.Controller;

import com.example.baitap2.Entity.Department;
import com.example.baitap2.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "departments";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("department", new Department());
        return "department_form";
    }

    @PostMapping
    public String createDepartment(@ModelAttribute Department department) {
        departmentService.saveDepartment(department);
        return "redirect:/departments";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Department dept = departmentService.getDepartmentById(id);
        model.addAttribute("department", dept);
        return "department_form";
    }

    @PostMapping("/{id}/update")
    public String updateDepartment(@PathVariable Integer id, @ModelAttribute Department department) {
        departmentService.updateDepartment(id, department);
        return "redirect:/departments";
    }

    @PostMapping("/{id}/delete")
    public String deleteDepartment(@PathVariable Integer id) {
        departmentService.deleteDepartment(id);
        return "redirect:/departments";
    }

    // Thay đổi trạng thái (POST /departments/{id}/status)
    @PostMapping("/{id}/status")
    public String changeStatus(@PathVariable Integer id) {
        departmentService.changeStatus(id);
        return "redirect:/departments";
    }
}
