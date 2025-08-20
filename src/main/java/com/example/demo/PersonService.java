package com.example.demo;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public Flux<Person> getAllPersons() {
        return personRepository.findAll();
    }

    public Mono<Person> getPersonById(Long id) {
        return personRepository.findById(id);
    }

    public Mono<Person> createPerson(Person person) {
        return personRepository.save(person);
    }

    public Mono<Person> updatePerson(Long id, Person person) {
        return personRepository.findById(id)
                .flatMap(existingPerson -> {
                    person.setId(id);
                    return personRepository.save(person);
                });
    }

    public Mono<Void> deletePerson(Long id) {
        return personRepository.deleteById(id);
    }

    public Mono<Boolean> personExists(Long id) {
        return personRepository.existsById(id);
    }
}
