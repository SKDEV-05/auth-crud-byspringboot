package com.skdev.crudsb.crudbyspringboot;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/persons")
public class PersonControllerAPI {
    final PersonRepository personRepository;

    public PersonControllerAPI(PersonRepository personRepository){
        this.personRepository = personRepository;
    }


    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons(){
        return new ResponseEntity<>(personRepository.findAll(), HttpStatus.OK) ;
    }

    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person){
        Person personCreated = personRepository.save(person);
        return new ResponseEntity<>(personCreated,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getElementById(@PathVariable Long id){
        Optional<Person> person = personRepository.findById(id);
        return person.map(value -> new ResponseEntity<>(value,HttpStatus.OK))
                .orElseGet(()-> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(@RequestBody Person newdata,@PathVariable Long id){
        Optional<Person> person = personRepository.findById(id);
        return person.map(value->{
            value.setName(newdata.getName());

            personRepository.save(value);
            return new ResponseEntity<>(value,HttpStatus.OK);
        }).orElseGet(()->new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Person> deletePerson(@PathVariable Long id){
        Optional<Person> person = personRepository.findById(id);
        return person.map(value->{
            personRepository.delete(value);
            return new ResponseEntity<>(value,HttpStatus.OK);
        }).orElseGet(()-> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

}
