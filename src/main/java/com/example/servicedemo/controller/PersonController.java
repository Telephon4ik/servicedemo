package com.example.servicedemo.controller;

import com.example.servicedemo.dto.Message;
import com.example.servicedemo.dto.Person;
import com.example.servicedemo.repository.PersonRepository;
import com.example.servicedemo.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    private final PersonRepository repository;
    private final PersonService service;

    public PersonController(PersonRepository repository,
                            PersonService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping
    public Iterable<Person> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Person getById(@PathVariable int id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found"));
    }

    @PostMapping
    public Person add(@RequestBody Person person) {
        return repository.save(person);
    }

    @PutMapping("/{id}")
    public Person update(@PathVariable int id, @RequestBody Person person) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found");
        }
        person.setId(id);
        return repository.save(person);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        repository.deleteById(id);
    }

    @GetMapping("/{p_id}/message")
    public List<Message> getMessages(@PathVariable int p_id) {
        return service.getMessagesByPerson(p_id);
    }

    @GetMapping("/{p_id}/message/{m_id}")
    public Message getMessage(@PathVariable int p_id,
                              @PathVariable int m_id) {
        return service.getMessageByPerson(p_id, m_id);
    }

    @PostMapping("/{p_id}/message")
    public Message addMessage(@PathVariable int p_id,
                              @RequestBody Message message) {
        return service.addMessageToPerson(p_id, message);
    }

    @DeleteMapping("/{p_id}/message/{m_id}")
    public void deleteMessage(@PathVariable int p_id,
                              @PathVariable int m_id) {
        service.deleteMessageFromPerson(p_id, m_id);
    }
}
