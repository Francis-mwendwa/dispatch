package org.dispatch.main.service.impl;

import org.dispatch.main.dto.UserDto;
import org.dispatch.main.entities.User;
import org.dispatch.main.repos.UserRepository;
import org.dispatch.main.service.UserService;
import org.springframework.stereotype.Service;


@Service
public class UserServiceeImpl implements UserService {

    private final UserRepository userRepository ;

    public UserServiceeImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User saceUser(UserDto userDto) {

        User user = new User( userDto.getUsername() ,userDto.getPassword() , userDto.getFullname());
        return userRepository.save(user) ;

    }
}
