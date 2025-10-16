package com.microservice.reports.repository;

import com.microservice.reports.entities.Comments;
import com.microservice.reports.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, Long> {

    List<Users> findAll();


    Users findByEmailUser(String email_user);

    @Transactional
    @Modifying
    @Query(value="SELECT * FROM  users c where c.email_user = :email_user", nativeQuery = true)
    Optional<Users> getASpecificUser(@Param("email_user") String email_user);

}
