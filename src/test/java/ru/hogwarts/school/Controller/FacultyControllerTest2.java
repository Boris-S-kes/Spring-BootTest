package ru.hogwarts.school.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import ru.hogwarts.school.controller.FacultyController;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.service.FacultyServiceImpl;

import static org.mockito.Mockito.doNothing;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FacultyController.class)
public class FacultyControllerTest2 {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    FacultyServiceImpl facultyService;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    public void getFacultyInfoTest2 () throws Exception {
        Long id = 1l;
        Faculty faculty = new Faculty(id, "liga", "black");
        when(facultyService.findFaculty(id)).thenReturn(faculty);
        mockMvc.perform(MockMvcRequestBuilders.get("/faculty/{id}", id)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$,id").value(id))
                .andExpect(jsonPath("$,name").value("liga"))
                .andExpect(jsonPath("$,color").value("black"));
    }
    @Test
    public void getFacultyInfoNotFoundTest() throws Exception {
        Long id = 12l;
        when(facultyService.findFaculty(id)).thenReturn(null);
        mockMvc.perform(MockMvcRequestBuilders.get("/faculty/{id}", id)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound());
    }
    @Test
    public void  createFacultyTest() throws Exception {
        Faculty requesFaculty = new Faculty(1l, "sadik","green");
        Faculty savedFaculty = new Faculty(3l, "ochnik","blue");
        when(facultyService.addFaculty(any(Faculty.class))).thenReturn(savedFaculty);
        mockMvc.perform(MockMvcRequestBuilders.post("/faculty")
                        .content(objectMapper.writeValueAsString(requesFaculty))
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$,id").value(3l))
                .andExpect(jsonPath("$,name").value("ochnik"))
                .andExpect(jsonPath("$,color").value("blue"));
    }

    @Test
    public void editFacultyTest() throws Exception {
        Faculty faculty = new Faculty(5l, "drawing", "white");
        when(facultyService.editFaculty(any(Faculty.class))).thenReturn(faculty);
        mockMvc.perform(MockMvcRequestBuilders.put("/faculty")
                        .content(objectMapper.writeValueAsString(faculty))
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5L))
                .andExpect(jsonPath("$.name").value("drawing"))
                .andExpect(jsonPath("$.color").value("white"));
    }
    @Test
    public void deleteFacultyTest() throws Exception {
        Long id = 2l;
        doNothing().when(facultyService).deleteFaculty(id);
        mockMvc.perform(MockMvcRequestBuilders.delete("/facultu/{id}",id))
                .andExpect(status().isOk());




    }


}
