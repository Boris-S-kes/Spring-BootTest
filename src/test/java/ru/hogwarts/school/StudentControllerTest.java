package ru.hogwarts.school;

import net.bytebuddy.agent.VirtualMachine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ru.hogwarts.school.controller.StudentController;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.Collection;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class StudentControllerTest {
    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private StudentRepository studentRepository;

    private String getBaseUrl() {
        return "http://localhost:" + port + "/student";
    }


    @Test
    void testGreatStudent() throws Exception {
        Student student = new Student();
        student.setName("Harry Potter");
        student.setAge(11);

        ResponseEntity<Student> response = restTemplate.postForEntity("http://localhost:" + port + "/student", student, Student.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("Harry Potter");
        assertThat(response.getBody().getAge()).isEqualTo(11);
    }

    @Test
    void testGetStudentInfo() throws Exception {
        Student student = new Student();
        student.setName("sldlld");
        student.setAge(13);
        Student created = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);
        Assertions.assertNotNull(created);

        ResponseEntity<Student> response = restTemplate.getForEntity("http://localhost:" + port + "/student/" + created.getId(), Student.class);
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertEquals(created.getId(), response.getBody().getId());
        Assertions.assertEquals("sldlld", response.getBody().getName());
        Assertions.assertEquals(12, response.getBody().getAge());
    }

    @Test
    void testEditStudent() throws Exception {
        Student student = new Student();
        student.setName("vernik");
        student.setAge(20);
        Student created = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);
        Assertions.assertNotNull(created);

        created.setAge(21);
        HttpEntity<Student> requestEntity = new HttpEntity<>(created);
        ResponseEntity<Student> response = restTemplate.exchange("http://localhost:" + port + "/student", HttpMethod.PUT, requestEntity, Student.class);
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertEquals(created.getId(), response.getBody().getId());
        Assertions.assertEquals("vernik", response.getBody().getId());
        Assertions.assertEquals(20, response.getBody().getAge());
    }

    @Test
    void testDeleteStudent() throws Exception {
        Student student = new Student();
        student.setName("rewer");
        student.setAge(15);
        Student created = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);
        Assertions.assertNotNull(created);

        ResponseEntity<Void> deleteResponse = restTemplate.exchange("http://localhost:" + port + "/student/" + created.getId(), HttpMethod.DELETE, null, Void.class);
        Assertions.assertEquals(HttpStatus.OK, deleteResponse.getStatusCode());
        ResponseEntity<Student> getResponse = restTemplate.getForEntity("http://localhost:" + port + "/student/" + created.getId(), Student.class);
        Assertions.assertEquals(HttpStatus.NOT_FOUND, getResponse.getStatusCode());
    }

    @Test
    void testFindStudent() throws Exception {
        Student student = new Student();
        student.setName("danil");
        student.setAge(14);
        restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);

        ResponseEntity<Collection<Student>> response = restTemplate.exchange("http://localhost:" + port + "/student?age=14", HttpMethod.GET, null, new ParameterizedTypeReference<Collection<Student>>() {
        });
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertFalse(response.getBody().isEmpty());
        Assertions.assertTrue(response.getBody().stream().anyMatch(s -> "danil".equals(s.getName())));
    }
}





