package br.edu.ifsp.bra.ifgram.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifsp.bra.ifgram.model.Post;
import br.edu.ifsp.bra.ifgram.service.PostService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api")
public class PostController {
    
    @Autowired
    PostService postService;

    @GetMapping("/posts")
    public ResponseEntity<List<Post>> getAllPosts() {
        List<Post> posts = postService.getAllPosts();
        return ResponseEntity.ok()
                    .body(posts);
    }

    @GetMapping("/post/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable String id) {
        Post post = postService.getPostById(id);
        if(post == null){
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok()
                .body(post);
    }

    @PostMapping("/posts")
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        Post created = postService.addPost(post);
        
        return ResponseEntity
                .created(null)
                .body(created);
    }
    
    @DeleteMapping("/post/{id}")
    public ResponseEntity<Post> deletePostById(@PathVariable String id) {
        Post deletedPost = postService.deletePost(id);
        if (deletedPost == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok().build();
    }

    @PutMapping("/post/{id}")
    public ResponseEntity<Post> updateUserById(@PathVariable String id, @RequestBody Post updatePost) {
        Post updatedPost = postService.updatePost(id, updatePost);
        return ResponseEntity
                .ok()
                .body(updatedPost);
    }
    
}
