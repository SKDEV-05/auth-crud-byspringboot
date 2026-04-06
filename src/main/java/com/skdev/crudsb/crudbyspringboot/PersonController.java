package com.skdev.crudsb.crudbyspringboot;

import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.filter.HiddenHttpMethodFilter;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/persons")
public class PersonController {
    final PersonRepository personReposotory;

    public PersonController(PersonRepository personReposotory) {
        this.personReposotory = personReposotory;
    }

    @GetMapping
    public String allUsersTable(Model model) {
        List<Person> allPersons = personReposotory.findAll();
        model.addAttribute("persons", allPersons);
        model.addAttribute("newPerson",new Person());
        return "index";
    }

    @GetMapping("/createPerson")
    public String createPersonPage(Model model, HttpSession session){
        Object userInSession = session.getAttribute("user");
        Person person = null;
        if(userInSession instanceof Optional){
            person = ((Optional<Person>) userInSession).orElse(null);
        } else if (userInSession instanceof  Person) {
            person = (Person) userInSession;
        }

        if(person == null || !"admin".equals(person.getRole())){
            return "redirect:/";
        }
        model.addAttribute("newPerson",new Person());
        return "addPerson";
    }

    @PostMapping("/addPerson")
    public String addPerson(@ModelAttribute("newPerson") Person person) {
        personReposotory.save(person);
        return "redirect:/persons";
    }

    @DeleteMapping("/deletePerson/{id}")
    public String deletePerson(@PathVariable Long id){
        personReposotory.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/editPerson/{id}")
    public String formEditPerson(@PathVariable Long id,Model model){
        Person person = personReposotory.findById(id).orElseThrow(() -> new RuntimeException("Person not found"));;
        model.addAttribute("personEdited",person);

        return "editPerson";
    }
    @PutMapping("/updatePerson/{id}")
    public String updatePerson(@PathVariable Long id, @ModelAttribute("personEdited") Person person, Model model){
        person.setId(id);
        personReposotory.save(person);
        return "redirect:/persons";
    }


}
