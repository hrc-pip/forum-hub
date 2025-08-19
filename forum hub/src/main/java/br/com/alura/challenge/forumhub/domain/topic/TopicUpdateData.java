package br.com.alura.challenge.forumhub.domain.topic;

public record TopicUpdateData(Long id, String title, String message, String authorId, String courseId) {
}
