package com.microservice.reports.controller;


import com.microservice.reports.entities.Users;
import com.microservice.reports.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UsersController {

   @Autowired
   private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }


    @GetMapping("/getAllUsers")
    public ResponseEntity<List<Users>> getALlUsers() {
        return new ResponseEntity<List<Users>>(usersService.getAllUsers(), HttpStatus.OK);
    }
}
