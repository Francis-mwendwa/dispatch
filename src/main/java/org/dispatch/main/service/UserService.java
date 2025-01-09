package org.dispatch.main.service;

import org.dispatch.main.dto.UserDto;
import org.dispatch.main.entities.User;

public interface UserService {
    User findByUsername (String username);
    User saceUser (UserDto userDto);

    void save(UserDto userDto);
}
