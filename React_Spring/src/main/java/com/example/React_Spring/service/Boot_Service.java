package com.example.React_Spring.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.React_Spring.entity.Boot_Entity;
import com.example.React_Spring.repository.Boot_Repository;

@Service
public class Boot_Service {

    @Autowired
    private Boot_Repository repo;

    public List<Boot_Entity> getAll() {
        return repo.findAll();
    }

    public Boot_Entity add_data(Boot_Entity entity) {
        return repo.save(entity); // save and return entity
    }


    public Boot_Entity updateData(int id, Boot_Entity entity) {
        entity.setId(id);
        return repo.save(entity);
    }

    public void deleteData(int id) {
        repo.deleteById(id);
    }
}
