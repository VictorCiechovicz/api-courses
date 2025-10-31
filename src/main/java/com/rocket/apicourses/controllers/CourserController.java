package com.rocket.apicourses.controllers;

import com.rocket.apicourses.entities.CourseEntity;
import com.rocket.apicourses.services.CourserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/api-courses")
@RequiredArgsConstructor
public class CourserController {

    private final CourserService courserService;

    @PostMapping("/create")
    public ResponseEntity<Object> createCourser(@RequestBody CourseEntity course) {
        try {
            var created = courserService.create(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

    @PutMapping("/edit")
    public ResponseEntity<Object> edit(@RequestBody CourseEntity course) {
        try {
            courserService.edit(course);
            return ResponseEntity.status(HttpStatus.OK).body("Curso atualizado com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> delete(@PathVariable UUID id) {
        try {
            courserService.delete(id);
            return ResponseEntity.status(HttpStatus.OK).body("Curso deletado com sucesso");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

    @GetMapping("/get")
    public ResponseEntity<Object> getAll() {
        var courses = courserService.getAll();
        return courses.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(courses);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Object> getById(@PathVariable UUID id) {
        var course = courserService.getById(id);
        return ResponseEntity.ok(course);
    }
}
