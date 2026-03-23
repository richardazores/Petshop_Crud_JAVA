package jay.springbootcrudpetshop.controller;

import jay.springbootcrudpetshop.model.Employee;
import jay.springbootcrudpetshop.model.Pet;
import jay.springbootcrudpetshop.services.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class PetController {

    @Autowired
    private PetService petService;


    @GetMapping("/pet")
    public String viewHomePage(Model model) {
        List<Pet> petList = petService.listAll();
        model.addAttribute("pets", petList);
        System.out.println("Get / ");
        return "views/pet/index";
    }

    /*New Employee*/
    @GetMapping("/addPet")
    public String add(Model model) {
        model.addAttribute("pets", new Pet());
        return "views/pet/add-pet";
    }

    /*Save*/
    @RequestMapping(value = "/saves", method = RequestMethod.POST)
    public String savePet(@ModelAttribute("pets") Pet pet) {
        petService.save(pet);
        return "redirect:/pet";
    }


    @RequestMapping("/update/{id}")
    public ModelAndView showEditPetPage(@PathVariable(name = "id") Long id) {
        ModelAndView mav = new ModelAndView("views/pet/edit");
        Pet pet = petService.get(id);
        mav.addObject("pets", pet);

        return mav;
    }

    @RequestMapping("/deleted/{id}")
    public String deletePet(@PathVariable(name = "id") Long id) {
        petService.delete(id);
        return "redirect:/pet";
    }

}
