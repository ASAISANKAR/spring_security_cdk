package com.example.springsecurity.Controller;

import com.example.springsecurity.Model.Users;
import com.example.springsecurity.config.SecurityConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Student {
  List<String> students = new ArrayList<>(java.util.Arrays.asList("Student1","Student2","Student3"));

  @Autowired
  private SecurityConfig securityConfig;

  @GetMapping("/")
  public String homeStudent() {
    return "Student Home";
  }

  @GetMapping("/names")
  public List<String> getStudentNames() {
    return students;
  }

  @PostMapping("/addname")
  public String addStudentName(@RequestBody String name) {
    students.add(name);
    return "Name added successfully";
  }

  @GetMapping("/csrf-token")
  public CsrfToken getCsrfToken(CsrfToken token) {
    return token;
  }

  @PostMapping("/adduser")
  public Users addUser(@RequestBody Users user)
  {
      return securityConfig.addUser(user);
  }

}
