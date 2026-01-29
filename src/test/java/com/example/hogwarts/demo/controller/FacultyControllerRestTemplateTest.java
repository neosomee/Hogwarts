package com.example.hogwarts.demo.controller;

import com.example.hogwarts.demo.model.Faculty;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FacultyControllerRestTemplateTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void contextLoads() {
        assertThat(restTemplate).isNotNull();
    }

    @Test
    void testDefaultMessage() {
        String result = restTemplate.getForObject(
                "http://localhost:" + port + "/",
                String.class
        );
        assertThat(result).isNotNull();
    }


    @Test
    void testGetFacultys() {
        String result = restTemplate.getForObject(
                "http://localhost:" + port + "/facultys",
                String.class
        );
        assertThat(result).isNotNull();
    }

    @Test
    void testPostFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("Hogwarts");
        faculty.setColor("Green");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Faculty> request = new HttpEntity<>(faculty, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                "http://localhost:" + port + "/facultys",
                request,
                String.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }


    @Test
    void testGetFacultyById() {
        String result = restTemplate.getForObject(
                "http://localhost:" + port + "/facultys/1",
                String.class
        );
        assertThat(result).isNotNull();
    }

    @Test
    void testUpdateFaculty() {
        Faculty faculty = new Faculty();
        faculty.setId(1L);
        faculty.setName("Slytherin");
        faculty.setColor("Green");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Faculty> request = new HttpEntity<>(faculty, headers);

        ResponseEntity<Void> response = restTemplate.exchange(
                "http://localhost:" + port + "/facultys",
                HttpMethod.PUT,
                request,
                Void.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }


    @Test
    void testDeleteFaculty() {
        ResponseEntity<String> response = restTemplate.exchange(
                "http://localhost:" + port + "/facultys/1",
                HttpMethod.DELETE,
                null,
                String.class
        );
        assertThat(response.getStatusCode().is4xxClientError()
                || response.getStatusCode().is5xxServerError()).isTrue();
    }

}
