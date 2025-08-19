package br.com.alura.challenge.forumhub.domain.course;

import jakarta.validation.constraints.NotBlank;

public record CourseData(
                         @NotBlank
                         String name,
                         String category) {
    public CourseData(Course course) {
        this(course.getName(), course.getCategory());
    }
}
