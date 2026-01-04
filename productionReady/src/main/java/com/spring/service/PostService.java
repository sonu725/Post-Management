package com.spring.service;


import com.spring.dtos.PostDtos;

import java.util.List;

public interface PostService {

    List<PostDtos> getAllPost();
    PostDtos createNewPost(PostDtos postDtos);

    PostDtos getPostById(Long id);

    PostDtos updateById( PostDtos postDtos, Long id);
}
