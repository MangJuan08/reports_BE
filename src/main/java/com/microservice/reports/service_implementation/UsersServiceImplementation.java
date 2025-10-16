package com.microservice.reports.service_implementation;

import com.microservice.reports.entities.Users;
import com.microservice.reports.repository.UsersRepository;
import com.microservice.reports.service.UsersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class UsersServiceImplementation implements UsersService {

    @Autowired
    private final UsersRepository usersRepository;

    public UsersServiceImplementation(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }


    @Override
    public List<Users> getAllUsers() {
        List<Users> res = usersRepository.findAll();
        return res;
    }
}
