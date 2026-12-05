package com.demo.userapi.infrastructure.adapter.in.web.controller;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.demo.userapi.domain.model.command.CreateUserCommand;
import com.demo.userapi.domain.model.command.UpdateUserCommand;
import com.demo.userapi.domain.model.result.UserResult;
import com.demo.userapi.domain.port.UserUseCase;
import com.demo.userapi.infrastructure.adapter.in.web.dto.Request.CreateUserRequest;
import com.demo.userapi.infrastructure.adapter.in.web.dto.Request.UpdateUserRequest;
import com.demo.userapi.infrastructure.adapter.in.web.dto.Response.UserResponse;
import com.demo.userapi.infrastructure.adapter.in.web.mapper.UserWebMapper;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController 
@RequestMapping ("/users")
public class UserController {
    
    private  final UserUseCase userUseCase;
    private  final UserWebMapper userWebMapper;


    public UserController(UserUseCase userUseCase, UserWebMapper userWebMapper) {
    this.userUseCase = userUseCase;
    this.userWebMapper = userWebMapper;
  }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest createUserRequest){

        CreateUserCommand  createUserCommand = userWebMapper.toCommand(createUserRequest);
        UserResult userResult = userUseCase.create(createUserCommand);
        UserResponse userResponse = userWebMapper.toResponse(userResult);

        return userResponse;

    }

    @GetMapping
    public List<UserResponse> listUsers() {
        List<UserResult> usersResult = userUseCase.list();
        return userWebMapper.toResponseList(usersResult);
    }
    
    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) {
        UserResult userResult = userUseCase.findById(id);
        if (userResult == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        UserResponse userResponse = userWebMapper.toResponse(userResult);
        return userResponse;
    }
    
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){
        return userUseCase.delete(id);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id,
                                   @RequestBody UpdateUserRequest updateUserRequest) {
        UpdateUserCommand updateUserCommand = userWebMapper.toCommand(id, updateUserRequest);
        UserResult userResult = userUseCase.update(updateUserCommand);
        if (userResult == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        return userWebMapper.toResponse(userResult);
    }
    

}
