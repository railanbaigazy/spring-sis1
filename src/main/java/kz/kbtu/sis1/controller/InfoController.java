package kz.kbtu.sis1.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class InfoController {
    @GetMapping("/info")
    public InfoResponse getInfo() {
        return new InfoResponse("Your Full Name", "Spring Framework", 1);
    }

    @PostMapping("/calculate")
    public CalculateResponse calculate(@RequestBody CalculateRequest request) {
        return new CalculateResponse(request.getA() + request.getB());
    }

    private static class InfoResponse {
        private final String student;
        private final String course;
        private final int week;

        public InfoResponse(String student, String course, int week) {
            this.student = student;
            this.course = course;
            this.week = week;
        }

        public String getStudent() {
            return student;
        }

        public String getCourse() {
            return course;
        }

        public int getWeek() {
            return week;
        }
    }

    private static class CalculateRequest {
        private int a;
        private int b;

        public int getA() {
            return a;
        }

        public void setA(int a) {
            this.a = a;
        }

        public int getB() {
            return b;
        }

        public void setB(int b) {
            this.b = b;
        }
    }

    private static class CalculateResponse {
        private final int result;

        public CalculateResponse(int result) {
            this.result = result;
        }

        public int getResult() {
            return result;
        }
    }
}