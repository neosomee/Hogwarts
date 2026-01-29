package com.example.hogwarts.demo.controller;

import com.example.hogwarts.demo.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentControllerRestTemplateTest {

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
    void testGetStudents() {
        String result = restTemplate.getForObject(
                "http://localhost:" + port + "/students",
                String.class
        );
        assertThat(result).isNotNull();
    }

    @Test
    void testPostStudents() {
        Student student = new Student();
        student.setName("Daniel");
        student.setAge(17);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Student> request = new HttpEntity<>(student, headers);


        ResponseEntity<Void> response = restTemplate.exchange(
                "http://localhost:" + port + "/students",
                HttpMethod.POST,
                request,
                Void.class
        );
    }



}
