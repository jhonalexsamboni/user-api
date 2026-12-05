package com.demo.userapi.application;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.demo.userapi.domain.model.command.CreateUserCommand;
import com.demo.userapi.domain.model.command.UpdateUserCommand;
import com.demo.userapi.domain.model.result.UserResult;
import com.demo.userapi.domain.port.UserUseCase;

@Service
public class UserService implements UserUseCase {

    private final AtomicLong nextId = new AtomicLong(1);

    private List<UserResult> users;

    public UserService(){
        this.users = new ArrayList<>();
    }

    @Override
    public UserResult create(CreateUserCommand createUserCommand) {
        UserResult userResult = new UserResult();
        userResult.setId(nextId.getAndIncrement());
        userResult.setIdentification(createUserCommand.getIdentification());
        userResult.setName(createUserCommand.getName());
        userResult.setLastName(createUserCommand.getLastName());
        userResult.setPhone(createUserCommand.getPhone());
        users.add(userResult);
        return userResult;
    }

    @Override
    public List<UserResult> list() {
       return users;
    }

    @Override
    public UserResult findById(Long id) {
        
        UserResult user =   users.stream()
            .filter(u -> u.getId().equals(id))
            .findFirst()
            .orElse(null);
    
        return user;
    }

    @Override
    public String delete(Long id) {
        try {
            users.removeIf(u -> u.getId().equals(id));
          
        } catch (Exception e) {
            return "Ocurrio un error al eliminar el usuario " + e.getMessage();
        }
          return "Se elimino el usuario con exito";
    }

    @Override
    public UserResult update(UpdateUserCommand updateUserCommand) {
        UserResult user = findById(updateUserCommand.getId());

        if (user == null) {
            return null;
        }

        user.setIdentification(updateUserCommand.getIdentification());
        user.setName(updateUserCommand.getName());
        user.setLastName(updateUserCommand.getLastName());
        user.setPhone(updateUserCommand.getPhone());
        return user;
    }

}
