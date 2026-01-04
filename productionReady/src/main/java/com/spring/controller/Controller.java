package com.spring.controller;

import com.spring.dtos.PostDtos;
import com.spring.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/post/api")
public class Controller {

    private final PostService postService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    PostDtos CreatePost(@RequestBody PostDtos postDtos){

        return postService.createNewPost(postDtos);
    }

    @GetMapping
    List<PostDtos> getAllPost(){
        return this.postService.getAllPost();
    }

    @GetMapping(path = "/{id}")
    PostDtos getPostById(@PathVariable Long id){
        return this.postService.getPostById(id);
    }

    @PutMapping(path="/{id}")
    PostDtos updateById(@RequestBody PostDtos postDtos , @PathVariable Long id){
        return this.postService.updateById(postDtos,id);
    }
}
