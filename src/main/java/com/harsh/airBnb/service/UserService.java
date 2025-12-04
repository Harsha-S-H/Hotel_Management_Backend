package com.harsh.airBnb.service;

import com.harsh.airBnb.dto.ProfileUpdateRequestDto;
import com.harsh.airBnb.dto.UserDto;
import com.harsh.airBnb.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
