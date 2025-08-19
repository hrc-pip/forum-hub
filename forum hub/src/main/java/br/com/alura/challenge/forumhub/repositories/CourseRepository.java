package br.com.alura.challenge.forumhub.repositories;

import br.com.alura.challenge.forumhub.domain.course.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
