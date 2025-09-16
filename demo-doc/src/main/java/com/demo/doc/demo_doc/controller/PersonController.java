package com.demo.doc.demo_doc.controller;

import com.demo.doc.demo_doc.entity.Person;
import com.demo.doc.demo_doc.repository.PersonRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // ✅ Endpoint: Fetch all people
    @GetMapping("/allPeople")
    public List<Person> getAllPeople() {
        return personRepository.findAll();
    }
}
