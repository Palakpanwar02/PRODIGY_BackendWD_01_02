package com.example.demo.Controller;
import com.example.demo.entity.User;
import com.example.demo.entity.homework;
import com.example.demo.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
public class homeworkController {
    private UserRepository myRepository;

    public homeworkController(UserRepository Repository) {
        this.myRepository = Repository;
    }

    @PostMapping("/Homework")
    public ResponseEntity<homework> createHomework(@RequestBody homework work) {
        homework createdHomework = myRepository.createInDatabase(work);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHomework);
    }

    @GetMapping("/Homework")
    public ResponseEntity<List<homework>> ReadAllHomework() {
        List<homework> readallhomework= myRepository.readAllFromDatabase();
        return ResponseEntity.status(HttpStatus.OK).body(readallhomework);
    }

    @GetMapping("/Homework/{id}")
    public ResponseEntity<homework> ReadParticularHomework(@PathVariable int id) {
        homework readpar =myRepository.readParticularFromDatabase(id);
        if(readpar == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(readpar);
    }

    @PutMapping("/Homework/{id}")
    public ResponseEntity<homework> UpdateHomework(@PathVariable int id, @RequestBody homework work) {
       homework updatehome = myRepository.UpdateInDatabase(id, work);
        if(updatehome == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(updatehome);
    }

    @DeleteMapping("/Homework/{id}")
    public ResponseEntity<Void> DeleteHomework(@PathVariable int id) {
        boolean deletee= myRepository.DeleteInDatabase(id);
        if (!deletee) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    @PostMapping("/User")
    public ResponseEntity<User> createUser(@Valid @RequestBody User obj) {
        User create = myRepository.createInHashMap(obj);
        return ResponseEntity.status(HttpStatus.CREATED).body(create);
    }

    @GetMapping("/User")
    public ResponseEntity<List<User>> ReadAllUser() {
        List<User> readAll = myRepository.readAllFromHashMap();
        return ResponseEntity.status(HttpStatus.OK).body(readAll);
    }

    @GetMapping("/User/{id}")
    public ResponseEntity<User> ReadParticularUser(@PathVariable UUID id) {
        User readParticular = myRepository.readParticularFromHashMap(id);
        if(readParticular == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(readParticular);
    }

    @PutMapping("/User/{id}")
    public ResponseEntity<User> UpdateHashMap(@PathVariable UUID id, @Valid @RequestBody User obj) {
        User update = myRepository.UpdateInHashMap(id, obj);
        if(update == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(update);
    }

    @DeleteMapping("/User/{id}")
    public ResponseEntity<Void> DeleteHashMap(@PathVariable UUID id) {
        boolean del = myRepository.DeleteInHashMap(id);
        if (!del) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
