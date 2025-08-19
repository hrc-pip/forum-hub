package br.com.alura.challenge.forumhub.domain.topic;

import br.com.alura.challenge.forumhub.domain.course.Course;
import br.com.alura.challenge.forumhub.domain.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Table(name = "topics")
@Entity(name = "Topic")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String message;

    @Column(name = "creation_date")
    private LocalDateTime creationDate;

    @Enumerated(EnumType.STRING)
    private TopicStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private User author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    private Boolean active;

    public Topic(String title, String message, User author, Course course) {
        this.title = title;
        this.message = message;
        this.author = author;
        this.course = course;
        this.creationDate = LocalDateTime.now();
        this.status = TopicStatus.UNRESOLVED;
        this.active = true;
    }

    public void updateInformation(TopicUpdateData data) {
        if (data.title() != null && !data.title().isBlank()) {
            this.title = data.title();
        }
        if (data.message() != null && !data.message().isBlank()) {
            this.message = data.message();
        }
    }

    public void deactivate() {
        this.active = false;
    }

    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getMessage() {
        return message;
    }
    public LocalDateTime getCreationDate() {
        return creationDate;
    }
    public TopicStatus getStatus() {
        return status;
    }
    public User getAuthor() {
        return author;
    }

    public Course getCourse() {
        return course;
    }
}