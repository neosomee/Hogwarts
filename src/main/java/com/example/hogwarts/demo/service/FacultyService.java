package com.example.hogwarts.demo.service;

import com.example.hogwarts.demo.model.Faculty;

import java.util.Collection;
import java.util.HashMap;

public class FacultyService {
    private final HashMap<Long, Faculty> facultys = new HashMap<>();  // ← students → faculty
    private long lastId = 0;

    public Faculty createFaculty(Faculty faculty) {
        faculty.setId(++lastId);
        this.facultys.put(faculty.getId(), faculty);
        return faculty;
    }

    public Faculty findFaculty(long id) {
        return facultys.get(id);
    }

    public Faculty editFaculty(Faculty faculty) {
        if (facultys.containsKey(faculty.getId()))
            return null;
        facultys.put(faculty.getId(), faculty);
        return faculty;
    }

    public Faculty deleteFaculty(long id) {
        return facultys.remove(id);
    }

    public Collection<Faculty> getAllFaculty() {
        return facultys.values();
    }
}