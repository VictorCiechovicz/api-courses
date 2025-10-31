package com.rocket.apicourses;

import com.rocket.apicourses.controllers.CourserController;
import com.rocket.apicourses.entities.CourseEntity;
import com.rocket.apicourses.services.CourserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;


import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CourserController.class)
@AutoConfigureMockMvc(addFilters = false)
class CourserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private CourserService courserService;

    @Autowired
    private CourserController courserController;

    @BeforeEach
    void setup() {
        // injeta manualmente o mock no controller
        ReflectionTestUtils.setField(courserController, "courserService", courserService);
    }

    @Test
    void deveCriarCursoComSucesso() throws Exception {


        String json = """
                    {
                        "name": "Java Básico",
                        "category": "Programação",
                        "teacher": "Victor",
                        "active": true
                    }
                """;

        mockMvc.perform(post("/api-courses/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())  // ou isOk(), dependendo do seu controller
                .andExpect(jsonPath("$.name").value("Java Básico"))
                .andExpect(jsonPath("$.teacher").value("Victor"));

        mockMvc.perform(post("/api-courses/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Curso cadastrado com sucesso")));
    }
}
