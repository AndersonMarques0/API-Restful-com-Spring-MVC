package br.edu.ifsp.bra.ifgram.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

import br.edu.ifsp.bra.ifgram.model.Post;

@Component
public class PostRepository {
    List<Post> posts;

    public PostRepository() {
        posts = new ArrayList<>();
    }

    public List<Post> getAll() {
        return posts;
    }

    public Post addPost(Post newPost) {
        posts.add(newPost);
        return posts.get(posts.size() - 1);
    }

    public Post update(String idPost, Post updatedPost) {
        Post postToUpdate = getById(idPost);
        postToUpdate.setId(updatedPost.getId());
        postToUpdate.setTitulo(updatedPost.getTitulo());
        postToUpdate.setConteudo(updatedPost.getConteudo());
        postToUpdate.setData(updatedPost.getData());
        return postToUpdate;
    }

    public Post delete(String idPost) {
        Post deletedPost = getById(idPost);
        posts.remove(deletedPost);
        return deletedPost;
    }

    public Post getById(String idPost){
        return posts
                .stream()
                .filter(post -> post.getId().equals(idPost))
                .findFirst()
                .orElse(null);
    }

}
