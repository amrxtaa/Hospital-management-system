package com.thymeleaf.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.thymeleaf.service.Department;
import com.thymeleaf.service.DepartmentService;


@Controller
public class DepartmentController {
	
	@Autowired
	public DepartmentService departmentService;

	
	@GetMapping("/departments")
    public String showDepartment(Model model) {
        List<Department> department = departmentService.getAllDepartment();
        if (department == null) {
        	department= new ArrayList<>();
        }
        model.addAttribute("department", department);
        return "department"; // Assuming you have a Thymeleaf template named "department.html"
    }
	
	@GetMapping("/insert_department") // Mapping to display the form
    public String showInsertDepartmentForm(Model model) {
        // You can add any data needed for the form to the model
        // For example, if you need to prepopulate fields or provide dropdown options
        // model.addAttribute("key", value);

        return "insert_department"; // Return the name of the HTML file (without extension)
    }
	
//	@GetMapping("/update_department") // Mapping to display the form
//    public String showUpdateDepartmentForm(Model model) {
//        // You can add any data needed for the form to the model
//        // For example, if you need to prepopulate fields or provide dropdown options
//        // model.addAttribute("key", value);
//
//        return "update_department"; // Return the name of the HTML file (without extension)
//    }
//    
//   
//    @PostMapping("/submit_department")
//    public String submitDepartment(Department department, RedirectAttributes redirectAttributes) {
//        // Save the submitted department to the database
//    	departmentService.saveDepartment(department);
//
//        // Redirect to the department page after form submission
//        redirectAttributes.addFlashAttribute("successMessage", "Department submitted successfully.");
//        return "redirect:/department";
//    }
//    
//    @GetMapping("/update_department/{id}")
//    public String showUpdateDepartmentForm(@PathVariable("id") int id, Model model) {
//        // Fetch the department by its ID and add it to the model
//    	Department department = departmentService.getDepartmentByDepartmentID(id);
//        model.addAttribute("department", department);
//        return "update_department";
//    }

//    @PostMapping("/submit_updated_department")
//    public String submitUpdatedDepartment(@ModelAttribute("department") Department department, RedirectAttributes redirectAttributes) {
//        // Update the department in the database
//    	departmentService.updateDepartmentName(department.getDepartmentID(), department.getName());
//
//        // Redirect to the department page after form submission
//        redirectAttributes.addFlashAttribute("successMessage", "Department updated successfully.");
//        return "redirect:/department";
//    }
//    
	
}
