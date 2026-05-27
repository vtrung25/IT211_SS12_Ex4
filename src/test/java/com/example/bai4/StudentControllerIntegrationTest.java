package com.example.bai4;

import com.example.bai4.entity.Student;
import com.example.bai4.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentControllerIntegrationTest {

    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Autowired
    private StudentRepository studentRepository;

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        // Xóa dữ liệu cũ để test không bị dính dữ liệu giữa các lần chạy.
        studentRepository.deleteAll();
    }

    @Test
    void createStudentAndGetById() {
        Student student = new Student(null, "SV001", "Nguyễn Văn A", "Công nghệ thông tin", 3.6);
        Student savedStudent = studentRepository.save(student);

        HttpResponse<String> response = sendGet("/api/students/" + savedStudent.getId());

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body()).contains("SV001");
    }

    @Test
    void getStudentByIdNotFoundReturns404Json() {
        HttpResponse<String> response = sendGet("/api/students/999");

        assertThat(response.statusCode()).isEqualTo(404);
        assertThat(response.body()).contains("Không tìm thấy sinh viên có id = 999");
        assertThat(response.body()).contains("\"status\":404");
    }

    private HttpResponse<String> sendGet(String path) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:" + port + path))
                    .GET()
                    .build();
            return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception exception) {
            throw new RuntimeException("Không gọi được API test", exception);
        }
    }
}





