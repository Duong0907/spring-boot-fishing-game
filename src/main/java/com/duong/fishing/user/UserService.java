package com.duong.fishing.user;

import com.duong.fishing.shared.exception.ApiException;
import com.duong.fishing.user.dto.UserDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserDto getUser(String username) {
        User user = userRepository
            .findByUsername(username)
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        return UserDto.from(user);
    }
}
