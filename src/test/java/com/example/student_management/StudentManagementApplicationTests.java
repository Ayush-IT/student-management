package com.example.student_management;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentManagementApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void rejectsInvalidStudentOnCreate() throws Exception {
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName":" ","lastName":"Lovelace","email":"not-an-email",
                                 "age":15,"department":""}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.firstName").value("First name is required"))
                .andExpect(jsonPath("$.email").value("Please provide a valid email"))
                .andExpect(jsonPath("$.age").value("Age must be at least 16"))
                .andExpect(jsonPath("$.department").value("Department is required"));
    }

    @Test
    void rejectsInvalidStudentOnUpdate() throws Exception {
        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName":"Ada","lastName":"Lovelace","email":"ada@example.com",
                                 "age":101,"department":"Mathematics"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.age").value("Age cannot exceed 100"));
    }

    @Test
    void rejectsValuesLongerThanDatabaseColumnLimits() throws Exception {
        String tooLongName = "A".repeat(101);

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName":"%s","lastName":"Lovelace","email":"ada@example.com",
                                 "age":20,"department":"Mathematics"}
                                """.formatted(tooLongName)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.firstName").value(
                        "First name must not exceed 100 characters"));
    }

    @Test
    void returnsNotFoundForMissingStudent() throws Exception {
        mockMvc.perform(get("/api/students/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Student not found with ID: 999999"));
    }

    @Test
    void returnsBadRequestForMalformedJson() throws Exception {
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value(
                        "Request body is missing or contains invalid JSON."));
    }

    @Test
    void returnsConflictForDuplicateEmail() throws Exception {
        String student = """
                {"firstName":"Ada","lastName":"Lovelace","email":"ada@example.com",
                 "age":20,"department":"Mathematics"}
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(student))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(student))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value(
                        "The request conflicts with existing student data."));
    }
}
