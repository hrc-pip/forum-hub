package br.com.alura.challenge.forumhub.services;

import br.com.alura.challenge.forumhub.domain.course.Course;
import br.com.alura.challenge.forumhub.domain.topic.*;
import br.com.alura.challenge.forumhub.domain.user.User;
import br.com.alura.challenge.forumhub.repositories.CourseRepository;
import br.com.alura.challenge.forumhub.repositories.TopicRepository;
import br.com.alura.challenge.forumhub.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicService {

    private final TopicRepository topicRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public TopicService(TopicRepository topicRepository, UserRepository userRepository, CourseRepository courseRepository) {
        this.topicRepository = topicRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public TopicDetails register(TopicRegistrationData data) {
        validateDuplicate(data.title(), data.message());

        User author = findUserById(data.authorId());
        Course course = findCourseById(data.courseId());

        Topic topic = new Topic(data.title(), data.message(), author, course);
        topicRepository.save(topic);

        return new TopicDetails(topic);
    }

    public Page<TopicListData> list(Pageable pagination) {
        return topicRepository.findAllByActiveTrue(pagination)
                .map(TopicDetails::new)
                .map(TopicListData::new);
    }

    @Transactional
    public TopicDetails update(TopicUpdateData data) {
        validateDuplicate(data.title(), data.message());

        Topic topic = topicRepository.findById(data.id())
                .orElseThrow(() -> new EntityNotFoundException("Topic with id not found"));
        topic.updateInformation(data);

        return new TopicDetails(topic);
    }

    public TopicDetails detail(Long id) {
        Topic topic = topicRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic with id " + id + " not found."));

        return new TopicDetails(topic);
    }

    @Transactional
    public void delete(Long id) {
        Topic topic = topicRepository.getReferenceById(id);
        topic.deactivate();
    }

    private void validateDuplicate(String title, String message) {
        if (topicRepository.existsByTitleAndMessage(title, message)) {
            throw new IllegalStateException("A topic with the same title and message already exists.");
        }
    }

    private User findUserById(Long authorId) {
        return userRepository.findById(authorId)
                .orElseThrow(() -> new EntityNotFoundException("Author with id " + authorId + " not found."));
    }

    private Course findCourseById(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course with id " + courseId + " not found."));
    }
}