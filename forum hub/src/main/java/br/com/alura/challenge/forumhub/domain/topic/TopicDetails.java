package br.com.alura.challenge.forumhub.domain.topic;
import br.com.alura.challenge.forumhub.domain.course.CourseData;
import br.com.alura.challenge.forumhub.domain.user.UserData;
import java.time.LocalDateTime;

public record TopicDetails(
        Long id,
        String title,
        String message,
        LocalDateTime creationDate,
        TopicStatus status,
        UserData author,
        CourseData course
) {
    public TopicDetails(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCreationDate(),
                topic.getStatus(),
                new UserData(topic.getAuthor()),
                new CourseData(topic.getCourse())
        );
    }
}
