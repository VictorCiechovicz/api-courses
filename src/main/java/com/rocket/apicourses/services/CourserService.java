package com.rocket.apicourses.services;

import com.rocket.apicourses.entities.CourseEntity;
import com.rocket.apicourses.repository.CourserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourserService {


    private final CourserRepository courseRepository;


    public CourseEntity create(CourseEntity course) {
        return courseRepository.save(course);
    }

    public CourseEntity edit(CourseEntity course) {
        var existing = courseRepository.findById(course.getId())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        existing.setName(course.getName());
        existing.setCategory(course.getCategory());
        existing.setTeacher(course.getTeacher());
        existing.setActive(course.getActive());

        return courseRepository.save(existing);
    }


    public void delete(UUID id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Curso não encontrado");
        }
        courseRepository.deleteById(id);
    }

    public List<CourseEntity> getAll() {
        return courseRepository.findAll();
    }

    public CourseEntity getById(UUID id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));
    }
}
