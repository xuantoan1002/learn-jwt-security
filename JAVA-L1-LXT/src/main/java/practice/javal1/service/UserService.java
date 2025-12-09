package practice.javal1.service;

import practice.javal1.dto.request.user.UserCreateRequest;
import practice.javal1.dto.request.user.UserUpdateRequest;
import practice.javal1.dto.response.user.UserResponse;
import practice.javal1.entity.User;

import java.util.List;

public interface UserService {
    UserResponse getUser(String id);
    UserResponse updateUser(UserUpdateRequest userCreateRequest, String id);
    void deleteUser(String id);
    UserResponse createUser(UserCreateRequest user);
    List<UserResponse> getAllUsers();
}
