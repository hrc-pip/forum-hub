package br.com.alura.challenge.forumhub.domain.user;

public record UserData(
        String name,
        String email) {
    public UserData(User user) {
        this(user.getName(), user.getUsername());
    }
}
