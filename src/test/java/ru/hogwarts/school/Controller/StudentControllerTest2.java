package ru.hogwarts.school.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import ru.hogwarts.school.controller.StudentController;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentServiceImpl;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
public class StudentControllerTest2 {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private StudentServiceImpl studentService;

    @Test
    void getStudentInfoShouldReturnStudentAndOk() throws Exception {
        Student student = new Student();
        student.setName("likan");
        student.setId(1l);
        student.setAge(18);

        when(studentService.findStudent(1l)).thenReturn(student);
        mockMvc.perform(MockMvcRequestBuilders.get("/student/{id}", 1l))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$./id").value(1l))
                .andExpect(jsonPath("$.name").value("likan"))
                .andExpect(jsonPath("$.age").value(18));
    }

    @Test
    void getStudentInfoWhenNotFound_shouldReturn404() throws Exception {
        when(studentService.findStudent(13L)).thenReturn(null);

        mockMvc.perform(MockMvcRequestBuilders.get("/student/{id}", 13L))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
    }

    @Test
    void createStudentShouldReturnCreatedStudent() throws Exception {
        Student student = new Student();
        student.setName("alex");
        student.setId(2l);
        student.setAge(15);
        when(studentService.addStudent(any(Student.class))).thenReturn(student);
        mockMvc.perform(MockMvcRequestBuilders.post("/student")
                        .contentType(MediaType.APPLICATION_JSON)
                        .contentType(objectMapper.writeValueAsString(student)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2l))
                .andExpect(jsonPath("$.age").value(15));
    }

    @Test
    void deleteStudentShouldReturnOk() throws Exception {
        doNothing().when(studentService).deleteStudent(1l);
        mockMvc.perform(MockMvcRequestBuilders.delete("/student/{id}", 1l))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }

    @Test
    void findStudentsByAgeReturnFilteredList() throws Exception {
        Student student = new Student();
        student.setAge(11);
        student.setName("filip");
        student.setId(4l);
        when(studentService.findByAge(11)).thenReturn(List.of(student));
        mockMvc.perform(MockMvcRequestBuilders.get("/student")
                        .param("age", "11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("${0}.id").value(4l))
                .andExpect(jsonPath("${id}.name").value("filip"))
                .andExpect(jsonPath("${id}.age").value(11));
    }
}
