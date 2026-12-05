package com.demo.userapi.infrastructure.adapter.in.web.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.demo.userapi.domain.model.command.CreateUserCommand;
import com.demo.userapi.domain.model.command.UpdateUserCommand;
import com.demo.userapi.domain.model.result.UserResult;
import com.demo.userapi.infrastructure.adapter.in.web.dto.Request.CreateUserRequest;
import com.demo.userapi.infrastructure.adapter.in.web.dto.Request.UpdateUserRequest;
import com.demo.userapi.infrastructure.adapter.in.web.dto.Response.UserResponse;

@Component
public class UserWebMapper {
    
    public CreateUserCommand toCommand(CreateUserRequest createUserRequest){
        
        CreateUserCommand createUserCommand = new CreateUserCommand();

        createUserCommand.setIdentification(createUserRequest.getIdentification());
        createUserCommand.setName(createUserRequest.getName());
        createUserCommand.setLastName(createUserRequest.getLastName());
        createUserCommand.setPhone(createUserRequest.getPhone());

        return createUserCommand;
    }

    public UpdateUserCommand toCommand(Long id, UpdateUserRequest updateUserRequest) {
        UpdateUserCommand updateUserCommand = new UpdateUserCommand();
        updateUserCommand.setId(id);
        updateUserCommand.setIdentification(updateUserRequest.getIdentification());
        updateUserCommand.setName(updateUserRequest.getName());
        updateUserCommand.setLastName(updateUserRequest.getLastName());
        updateUserCommand.setPhone(updateUserRequest.getPhone());
        return updateUserCommand;
    }

    public UserResponse toResponse(UserResult userResult){
        
        UserResponse userResponse = new UserResponse();

       userResponse.setId(userResult.getId());
       userResponse.setIdentification(userResult.getIdentification());
       userResponse.setName(userResult.getName());
       userResponse.setLastName(userResult.getLastName());
       userResponse.setPhone(userResult.getPhone());

        return userResponse;
    }

    public List<UserResponse> toResponseList(List<UserResult> userResults) {
        List<UserResponse> userResponses = new ArrayList<>();
        for (UserResult userResult : userResults) {
            userResponses.add(toResponse(userResult));
        }
        return userResponses;
    }
}
