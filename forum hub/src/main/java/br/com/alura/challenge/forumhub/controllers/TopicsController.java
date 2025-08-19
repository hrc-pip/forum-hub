package br.com.alura.challenge.forumhub.controllers;

import br.com.alura.challenge.forumhub.domain.topic.TopicUpdateData;
import br.com.alura.challenge.forumhub.domain.topic.TopicRegistrationData;
import br.com.alura.challenge.forumhub.domain.topic.TopicDetails;
import br.com.alura.challenge.forumhub.domain.topic.TopicListData;
import br.com.alura.challenge.forumhub.services.TopicService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topics")
public class TopicsController {

    @Autowired
    private TopicService topicService;

    @PostMapping
    public ResponseEntity<TopicDetails> register(@RequestBody @Valid TopicRegistrationData data, UriComponentsBuilder uriBuilder) {
        TopicDetails topicDetails = topicService.register(data);
        URI uri = uriBuilder.path("/topics/{id}").buildAndExpand(topicDetails.id()).toUri();
        return ResponseEntity.created(uri).body(topicDetails);
    }

    @GetMapping
    public ResponseEntity<Page<TopicListData>> list(@PageableDefault(size = 10, sort = {"creationDate"}, direction = Sort.Direction.ASC) Pageable pagination) {
        var page = topicService.list(pagination);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    public ResponseEntity<TopicDetails> update(@RequestBody @Valid TopicUpdateData data) {
        var updatedTopic = topicService.update(data);
        return ResponseEntity.ok(updatedTopic);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicDetails> detail(@PathVariable Long id) {
        var topic = topicService.detail(id);
        return ResponseEntity.ok(topic);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        topicService.delete(id);
        return ResponseEntity.noContent().build();
    }
}