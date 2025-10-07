package com.crio.learning_navigator.StudentController;

import com.crio.learning_navigator.controller.StudentController;
import com.crio.learning_navigator.dto.StudentResponse;
import com.crio.learning_navigator.exception.GlobalExceptionHandler;
import com.crio.learning_navigator.exception.ResourceNotFoundException;
import com.crio.learning_navigator.exception.StudentNotEnrolledException;
import com.crio.learning_navigator.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
@Import(GlobalExceptionHandler.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Test
    void enrollExam_success() throws Exception {
        // given
        StudentResponse mockResponse = new StudentResponse();
        mockResponse.setId(1L);
        mockResponse.setName("John Doe");

        when(studentService.enrollExam(1L, 10L)).thenReturn(mockResponse);

        // when + then
        mockMvc.perform(post("/students/1/exams/10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void enrollExam_studentNotFound() throws Exception {
        when(studentService.enrollExam(1L, 10L))
                .thenThrow(new ResourceNotFoundException("Student does not exist"));

        mockMvc.perform(post("/students/1/exams/10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void enrollExam_notEnrolledInSubject() throws Exception {
        when(studentService.enrollExam(1L, 10L))
                .thenThrow(new StudentNotEnrolledException ("Student must be enrolled in subject before enrolling for exam"));

        mockMvc.perform(post("/students/1/exams/10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}


