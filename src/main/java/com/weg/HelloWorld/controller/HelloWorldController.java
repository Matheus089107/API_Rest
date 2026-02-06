package com.weg.HelloWorld.controller;

import com.weg.HelloWorld.Repository.HelloWorldRepository;
import com.weg.HelloWorld.model.Usuario;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@RestController
@RequestMapping("/helloWorld")
public class HelloWorldController {
    HelloWorldRepository repository = new HelloWorldRepository();
    @GetMapping
    public String helloWorld(){
        return "Hello World";
    }
    @GetMapping("/{id}")
    public Usuario VerUsers(@PathVariable int id) throws SQLException {
        return repository.getNome(id);
    }
    @PostMapping("/add")
    public Usuario addUser(@RequestBody Usuario user) throws SQLException{
        return repository.addUser(user);
    }
    @DeleteMapping("/dltUser/{id}")
    public String dltUser(@PathVariable int id) throws SQLException{
        return repository.dltUser(id);
    }
    @PutMapping("/UpdUser/{id}")
    public Usuario updUser(@RequestBody Usuario user,@PathVariable int id) throws SQLException{
        return repository.updUser(user, id);
    }
}
