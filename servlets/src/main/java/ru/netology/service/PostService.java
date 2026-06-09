package ru.netology.service;

import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;
import ru.netology.repository.PostRepository;

import java.util.List;
import java.util.Optional;

public class PostService {
  private final PostRepository repository;

  public PostService(PostRepository repository) {
    this.repository = repository;
  }

  public Post getById(long id) {
    Optional<Post> post = Optional.ofNullable(repository.getById(id));
    if (post.isEmpty()) {
      throw new NotFoundException();
    }
    return post.get();
  }

  public List<Post> all() {
    return null;
  }

  public Object save(Post post) {
      return null;
  }

  public void removeById(long id) {
  }
}