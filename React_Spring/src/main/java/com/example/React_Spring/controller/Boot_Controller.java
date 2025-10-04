package com.example.React_Spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.React_Spring.entity.Boot_Entity;
import com.example.React_Spring.service.Boot_Service;

@CrossOrigin(origins = "http://localhost:3001")
@RestController
@RequestMapping("/api/posts")
public class Boot_Controller {

    @Autowired
    private Boot_Service service;

    // Get all posts
    @GetMapping
    public List<Boot_Entity> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Boot_Entity addPost(@RequestBody Boot_Entity entity) {
        return service.add_data(entity); // return the saved entity
    }


    // Update post
    @PutMapping("/{id}")
    public Boot_Entity updateData(@PathVariable int id, @RequestBody Boot_Entity entity) {
        return service.updateData(id, entity);
    }

    // Delete post
    @DeleteMapping("/{id}")
    public void deleteData(@PathVariable int id) {
        service.deleteData(id);
    }
}
