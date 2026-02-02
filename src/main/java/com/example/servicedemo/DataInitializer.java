package com.example.servicedemo;

import com.example.servicedemo.dto.Message;
import com.example.servicedemo.dto.Person;
import com.example.servicedemo.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(PersonRepository personRepository) {
        return args -> {

            if (personRepository.count() == 0) {

                Person p1 = new Person("Василий", "Викторович", "Петрушин",
                        LocalDate.of(2001, 1, 1));

                Person p2 = new Person("Петр", "Иванович", "Васильев",
                        LocalDate.of(2002, 2, 2));

                Message m1 = new Message("Привет", "Тестовое сообщение", LocalDateTime.now());
                Message m2 = new Message("Важно", "Еще одно сообщение", LocalDateTime.now());

                p1.addMessage(m1);
                p2.addMessage(m2);

                personRepository.save(p1);
                personRepository.save(p2);
            }
        };
    }
}