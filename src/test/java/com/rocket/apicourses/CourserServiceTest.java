package com.rocket.apicourses;

import com.rocket.apicourses.entities.CourseEntity;
import com.rocket.apicourses.repository.CourserRepository;
import com.rocket.apicourses.services.CourserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourserServiceTest {

    @Mock
    private CourserRepository courserRepository;

    @InjectMocks
    private CourserService courserService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void deveCriarCursoComSucesso() {
        CourseEntity course = new CourseEntity();
        course.setName("Spring Security");
        when(courserRepository.save(any(CourseEntity.class))).thenReturn(course);

        var result = courserService.create(course);

        assertEquals("Spring Security", result.getName());
        verify(courserRepository, times(1)).save(course);
    }

    @Test
    void deveBuscarCursoPorId() {
        UUID id = UUID.randomUUID();
        CourseEntity course = new CourseEntity();
        course.setId(id);
        course.setName("Spring Boot");

        when(courserRepository.findById(id)).thenReturn(Optional.of(course));

        var found = courserService.getById(id);
        assertEquals("Spring Boot", found.getName());
    }
}