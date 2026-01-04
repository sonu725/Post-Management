package com.spring.service;

import com.spring.dtos.PostDtos;
import com.spring.enitiy.PostEntity;
import com.spring.exceptionHandler.ResourceNotFoundException;
import com.spring.repository.PostRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService{

    private final PostRepo postRepo;
    private final ModelMapper modelMapper;
    @Override
    public List<PostDtos> getAllPost() {

        return this.postRepo.findAll().stream().map(postEntity -> this.modelMapper.map(postEntity,PostDtos.class)).collect(Collectors.toList());
    }

    @Override
    public PostDtos createNewPost(PostDtos postDtos) {

        PostEntity pst = this.modelMapper.map(postDtos, PostEntity.class);
        System.out.println(pst);
        PostEntity save = this.postRepo.save(pst);
        return this.modelMapper.map(save,PostDtos.class);
    }

    @Override
    public PostDtos getPostById(Long id) {

       PostEntity postEntity = this.postRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Post not found  by this id "+id));

       return this.modelMapper.map(postEntity,PostDtos.class);
    }

    @Override
    public PostDtos updateById(PostDtos postDtos, Long id) {

        PostEntity postEntity = this.postRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post is not Found by this id" + id));

        postEntity.setTitle(postDtos.getTitle());
        postEntity.setDescription(postDtos.getDescription());
        return this.modelMapper.map(this.postRepo.save(postEntity),PostDtos.class);
    }
}
