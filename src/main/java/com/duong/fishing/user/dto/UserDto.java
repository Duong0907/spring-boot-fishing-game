package com.duong.fishing.user.dto;

import com.duong.fishing.user.User;

public record UserDto(Long id, String username, String role, long coins) {

    public static UserDto from(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getRole().name(), user.getCoins());
    }
}
