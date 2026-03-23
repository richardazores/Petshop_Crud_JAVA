package jay.springbootcrudpetshop.controller;

import jay.springbootcrudpetshop.model.Employee;
import jay.springbootcrudpetshop.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /*list employee*/
    @GetMapping("/")
    public String viewHomePage(Model model) {
        List<Employee> employeeList = employeeService.listAll();
        model.addAttribute("employees", employeeList);
        System.out.println("Get / ");
        return "views/employee/index";
    }

    /*New Employee*/
    @GetMapping("/add-employee")
    public String add(Model model) {
        model.addAttribute("employees", new Employee());
        return "views/employee/create";
    }

    /*Save*/
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String saveEmployee(@ModelAttribute("employees") Employee employee) {
        employeeService.save(employee);
        return "redirect:/";
    }

    /*update*/
    @RequestMapping("/edit/{id}")
    public ModelAndView showEditEmployeePage(@PathVariable(name = "id") Long id) {
        ModelAndView mav = new ModelAndView("views/employee/update");
        Employee employee = employeeService.get(id);
        mav.addObject("employees", employee);

        return mav;
    }

    /*delete*/
    @RequestMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable(name = "id") Long id) {
        employeeService.delete(id);
        return "redirect:/";
    }

}
