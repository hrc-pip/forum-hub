package br.com.alura.challenge.forumhub.domain.topic;
import java.time.LocalDateTime;

public record TopicListData(
        Long id,
        String title,
        String message,
        LocalDateTime creationDate,
        TopicStatus status,
        String name,
        String course
) {

    public TopicListData(TopicDetails topic) {
        this(
                topic.id(),
                topic.title(),
                topic.message(),
                topic.creationDate(),
                topic.status(),
                topic.author().name(),
                topic.course().name()
        );
    }
}