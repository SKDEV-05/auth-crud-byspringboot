package com.skdev.crudsb.crudbyspringboot;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/")
public class LoginController {

    final PersonRepository personRepository;
    LoginController(PersonRepository personRepository){
        this.personRepository=personRepository;
    }


    @GetMapping
    public String goToLogin(Model model){
        model.addAttribute("donnes", new Person());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("donnes") Person person, HttpServletRequest request, HttpSession httpSession){
        Optional<Person> personLogin = personRepository.findByEmailAndName(person.getEmail(),person.getName());
        if(personLogin.isPresent()){
            HttpSession session = request.getSession(true);
            session.setAttribute("user",personLogin.get());
            return "redirect:/persons";
        }
        return "redirect:/?error=1";
    }



}
