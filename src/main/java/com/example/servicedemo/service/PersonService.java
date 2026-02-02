package com.example.servicedemo.service;

import com.example.servicedemo.dto.Message;
import com.example.servicedemo.dto.Person;
import com.example.servicedemo.repository.MessageRepository;
import com.example.servicedemo.repository.PersonRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PersonService {

    private final PersonRepository personRepository;
    private final MessageRepository messageRepository;

    public PersonService(PersonRepository personRepository,
                         MessageRepository messageRepository) {
        this.personRepository = personRepository;
        this.messageRepository = messageRepository;
    }

    public Message addMessageToPerson(int personId, Message message) {
        Person person = personRepository.findById(personId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                "Person not found"));

        message.setTime(LocalDateTime.now());
        person.addMessage(message);

        personRepository.save(person);

        return message;
    }

    public void deleteMessageFromPerson(int personId, int messageId) {
        Person person = personRepository.findById(personId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));

        Message message = person.getMessages().stream()
                .filter(m -> m.getId() == messageId)
                .findFirst()
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));

        person.removeMessage(message);
        personRepository.save(person);
    }

    public List<Message> getMessagesByPerson(int personId) {
        Person person = personRepository.findById(personId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));

        return person.getMessages();
    }

    public Message getMessageByPerson(int personId, int messageId) {
        return getMessagesByPerson(personId).stream()
                .filter(m -> m.getId() == messageId)
                .findFirst()
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
