package com.demo.userapi.domain.port;

import java.util.List;

import com.demo.userapi.domain.model.command.CreateUserCommand;
import com.demo.userapi.domain.model.command.UpdateUserCommand;
import com.demo.userapi.domain.model.result.UserResult;

public interface UserUseCase {
    
    public UserResult create(CreateUserCommand CreateUserCommand);

    public List<UserResult> list();

    public UserResult findById(Long id);

    public String delete(Long id);

    public UserResult update(UpdateUserCommand updateUserCommand);
    
}
