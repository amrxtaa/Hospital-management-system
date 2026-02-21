package com.thymeleaf.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.thymeleaf.service.Procedures;
import com.thymeleaf.service.ProceduresService;
import org.springframework.ui.Model;

@Controller
public class ProceduresController {

	@Autowired
	public ProceduresService proceduresService;

	
	@GetMapping("/procedures")
    public String showProcedures(Model model) {
        List<Procedures> procedures = proceduresService.getAllProcedures();
        if (procedures == null) {
        	procedures= new ArrayList<>();
        }
        model.addAttribute("procedures", procedures);
        return "procedures"; // Assuming you have a Thymeleaf template named "procedures.html"
    }
	
	@GetMapping("/insert_procedure") // Mapping to display the form
    public String showInsertProcedureForm(Model model) {
        // You can add any data needed for the form to the model
        // For example, if you need to prepopulate fields or provide dropdown options
        // model.addAttribute("key", value);

        return "insert_procedure"; // Return the name of the HTML file (without extension)
    }
	
	@GetMapping("/update_procedure") // Mapping to display the form
    public String showUpdateProcedureForm(Model model) {
        // You can add any data needed for the form to the model
        // For example, if you need to prepopulate fields or provide dropdown options
        // model.addAttribute("key", value);

        return "update_procedure"; // Return the name of the HTML file (without extension)
    }
    
   
    @PostMapping("/submit_procedure")
    public String submitProcedure(Procedures procedures, RedirectAttributes redirectAttributes) {
        // Save the submitted procedure to the database
        proceduresService.saveProcedure(procedures);

        // Redirect to the procedures page after form submission
        redirectAttributes.addFlashAttribute("successMessage", "Procedure submitted successfully.");
        return "redirect:/procedures";
    }
    
    @GetMapping("/update_procedure/{id}")
    public String showUpdateProcedureForm(@PathVariable("id") int id, Model model) {
        // Fetch the procedure by its ID and add it to the model
        Procedures procedure = proceduresService.getProcedureByCode(id);
        model.addAttribute("procedure", procedure);
        return "update_procedure";
    }

    @PostMapping("/submit_updated_procedure")
    public String submitUpdatedProcedure(@ModelAttribute("procedure") Procedures procedure, RedirectAttributes redirectAttributes) {
        // Update the procedure in the database
        proceduresService.updateProcedureCost(procedure.getCode(), procedure.getCost());

        // Redirect to the procedures page after form submission
        redirectAttributes.addFlashAttribute("successMessage", "Procedure updated successfully.");
        return "redirect:/procedures";
    }
    
//    @PostMapping("/submit_updated_procedure")
//    public String submitUpdatedProcedure(Procedures procedures, RedirectAttributes redirectAttributes) {
//        // Save the updated procedure to the database or call the appropriate service method
//        proceduresService.updateProcedureCost(procedures);
//
//        // Redirect to the procedures page after form submission
//        redirectAttributes.addFlashAttribute("successMessage", "Procedure updated successfully.");
//        return "redirect:/procedures";
//    }
    
    
    
    
    
    
    
    
    
//    @PutMapping("/submit_updated_proceduree")
//    public String submitUpdatedProcedure(Procedures procedures, RedirectAttributes redirectAttributes) {
//        // Save the submitted procedure to the database
//        proceduresService.saveProcedure(procedures);
//
//        // Redirect to the procedures page after form submission
//        redirectAttributes.addFlashAttribute("successMessage", "Procedure submitted successfully.");
//        return "redirect:/procedures";
//    }
//    
    
//    @GetMapping("/update_procedure") // Mapping to display the update form
//    public String showUpdateProcedureForm(@PathVariable Long id, Model model) {
//        // Fetch the procedure by its ID
//        Procedures procedure = proceduresService.getProcedureById(id);
//        
//        // Add the procedure to the model
//        model.addAttribute("procedure", procedure);
//        
//        // Return the name of the HTML file (without extension)
//        return "update_procedure";
//    }
    
    
    
    
    
    
    
	
}
