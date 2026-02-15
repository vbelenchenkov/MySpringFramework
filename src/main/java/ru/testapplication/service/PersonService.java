package ru.testapplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.testapplication.dto.PersonDto;

@Component
public class PersonService {
    @Autowired
    private PersonDto personDto;
    public String getPersonName () {
        return personDto.getName();
    }
}
