package br.edu.ifsp.bra.ifgram.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.edu.ifsp.bra.ifgram.model.Post;
import br.edu.ifsp.bra.ifgram.repository.PostRepository;

@Component
public class PostService {
    
    @Autowired
    PostRepository postRepository;

    public List<Post> getAllPosts(){
        List<Post> all = postRepository.getAll();
        return all;
    }

    public Post getPostById(String idPost) {
        Post post = postRepository.getById(idPost);
        return post;
    }

    public Post addPost(Post newPost){
        if (newPost.getData() == null) {
            newPost.setData(java.time.LocalDate.now());
        }
        Post freshPost = postRepository.addPost(newPost);
        return freshPost;
    }


    public Post updatePost(String idPost, Post updatePost){
        Post updated = postRepository.update(idPost, updatePost);
        return updated;
    }

    public Post deletePost(String idPost){
        Post deleted = postRepository.delete(idPost);
        return deleted;
    }

}
