package ru.hogwarts.school.Controller;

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
import ru.hogwarts.school.model.Faculty;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Collection;



@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FacultyControllerTest {
    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String getBaseUrl() {
        return "http://localHost:" + port + "/faculty";
    }

    @Test
    void createFaculty() throws Exception {
        Faculty faculty = new Faculty();
        faculty.setName("sjfkss");
        faculty.setColor("red");
        ResponseEntity<Faculty> response = restTemplate.postForEntity(getBaseUrl(), faculty, Faculty.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("sjfkss");
        assertThat(response.getBody().getColor()).isEqualTo("red");
    }

    @Test
    void testGetFacultyInfo() throws Exception {
        Faculty faculty = new Faculty();
        faculty.setName("defender");
        faculty.setColor("black");
        Faculty created = restTemplate.postForObject(getBaseUrl(), faculty, Faculty.class);
        ResponseEntity<Faculty> response = restTemplate.getForEntity(getBaseUrl() + "/" + created.getId(), Faculty.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isEqualTo(created.getId());
        assertThat(response.getBody().getName()).isEqualTo("defender");
    }

    @Test
    void testEditFaculty() throws Exception {
        Faculty faculty = new Faculty();
        faculty.setName("wereteno");
        faculty.setColor("green");
        Faculty crtated = restTemplate.postForObject(getBaseUrl(), faculty, Faculty.class);


        crtated.setName("lilia western");
        crtated.setColor("blue,violet");

        ResponseEntity<Faculty> response = restTemplate.exchange(getBaseUrl(), HttpMethod.PUT, new HttpEntity<>(crtated), Faculty.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("lilia western");
        assertThat(response.getBody().getColor()).isEqualTo("blue,violet");
    }


    @Test
    void deleteFacultuTest() throws Exception {
        Faculty faculty = new Faculty();
        faculty.setName("jordan");
        faculty.setColor("orange");
        Faculty created = restTemplate.postForObject(getBaseUrl(), faculty, Faculty.class);
        ResponseEntity<Void> deleteResponse = restTemplate.exchange(getBaseUrl() + "/" + created.getId(), HttpMethod.DELETE, null, Void.class);
        assertThat(deleteResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        ResponseEntity<Faculty> getResponse = restTemplate.getForEntity(getBaseUrl() + "/" + created.getId(), Faculty.class);
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void findFacultiesByColorTest() throws Exception {
        Faculty faculty = new Faculty();
        faculty.setName("kristal");
        faculty.setColor("yellow");
        restTemplate.postForObject(getBaseUrl(), faculty, Faculty.class);
        ResponseEntity<Collection<Faculty>> response = restTemplate.exchange(getBaseUrl() + "?color=yellow", HttpMethod.GET, null, new ParameterizedTypeReference<Collection<Faculty>>() {
        });
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).isNotEmpty();
        assertThat(response.getBody())
                .extracting(Faculty::getColor)
                .contains("yellow");
    }
}
