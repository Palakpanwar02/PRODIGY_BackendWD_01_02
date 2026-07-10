package com.example.demo.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class User {
    private UUID id;
  //  @NotBlank(message = "Name is Empty!!")
    private String name;
 //   @NotBlank(message = "Email is empty!!")
    @Email()
    private String email;
   // @Min(value = 1, message = "Age must be greater than 0")
    private Integer age;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public User() {
    }

}
