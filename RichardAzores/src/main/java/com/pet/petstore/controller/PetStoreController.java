package com.pet.petstore.controller;

import com.pet.petstore.model.Employee;
import com.pet.petstore.model.Pet;
import com.pet.petstore.repository.PetRepository;
import com.pet.petstore.service.EmployeeService;
import com.pet.petstore.service.PetList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class PetStoreController {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private PetList petList;

    @GetMapping("/")
    public String getHomePage(Model model){
        model.addAttribute("employees",employeeService.getEmployee());
        return "home";
    }

    @GetMapping("/employee")
    public String getEmployeeForm(Model model){
        model.addAttribute("employee", new Employee());
        return "employee";
    }

    @PostMapping("/employee")
    public String saveEmployee(@ModelAttribute Employee employee, Model model){
        employeeService.saveEmployee(employee);
        model.addAttribute("employees",employeeService.getEmployee());
        return "home";
    }

    @GetMapping("/petlist")
    public String getPet(Model model){
        model.addAttribute("pets", petList.getPet());
        return "petlist";
    }

    @GetMapping("/addpet")
    public String getPetForm(Model model){
        model.addAttribute("pet", new Pet());
        return "addpet";
    }

    @PostMapping("/addpet")
    public String savePet(@ModelAttribute Pet pet, Model model){
        petList.savePet(pet);
        model.addAttribute("pets",petList.getPet());
        return "petlist";

    }


    @RequestMapping("/deleted/{id}")
    public String deletePet(@PathVariable(name = "id") Long id) {
        petList.delete(id);
        return "redirect:/petlist";
    }



}
