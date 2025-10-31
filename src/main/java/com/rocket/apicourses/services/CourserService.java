package com.rocket.apicourses.services;

import com.rocket.apicourses.entities.CourseEntity;
import com.rocket.apicourses.repository.CourserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourserService {


    private final CourserRepository couserRepository;


    public ResponseEntity<Object> create(CourseEntity course) {
        try {
            couserRepository.save(course);
            return ResponseEntity.ok().body("Curso cadastrado com sucesso");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error. Não foi possível cadastrar o curso!");
        }

    }

    public ResponseEntity<Object> edit(CourseEntity course) {
        try {

            var existingCourseOpt = couserRepository.findById(course.getId());

            if (existingCourseOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Curso não encontrado");
            }

            CourseEntity existingCourse = existingCourseOpt.get();

            existingCourse.setName(course.getName());
            existingCourse.setCategory(course.getCategory());
            existingCourse.setTeacher(course.getTeacher());
            existingCourse.setActive(course.getActive());


            couserRepository.save(existingCourse);

            return ResponseEntity.ok().body("Curso atualizado com sucesso");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao editar o curso: " + e.getMessage());
        }
    }


    public ResponseEntity<Object> delete(UUID id) {
        try {
            couserRepository.deleteById(id);
            return ResponseEntity.ok().body("Curso deletado com sucesso");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error. Não foi possível deletar o curso!");
        }


    }

    public ResponseEntity<Object> getAll() {
        try {
            var coursers = couserRepository.findAll();
            return ResponseEntity.ok().body(coursers);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }

    }

    public ResponseEntity<Object> getById(UUID id) {
        try {
            var courser = couserRepository.findById(id);
            return ResponseEntity.ok().body(courser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }

    }
}
