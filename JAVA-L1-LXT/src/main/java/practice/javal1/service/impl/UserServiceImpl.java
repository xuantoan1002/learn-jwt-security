package practice.javal1.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import practice.javal1.dto.request.user.UserCreateRequest;
import practice.javal1.dto.request.user.UserUpdateRequest;
import practice.javal1.dto.response.user.UserResponse;
import practice.javal1.entity.User;
import practice.javal1.exception.user.UserNotFound;
import practice.javal1.exception.user.UsernameExist;
import practice.javal1.mapper.UserMapper;
import practice.javal1.repository.UserRepository;
import practice.javal1.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
    @Autowired
    private  UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;


    @Override
    public UserResponse getUser(String id) {
       User u =  userRepository.findUserById(id);
       if (u == null) {
           throw new UserNotFound("User not found");
       }
       return userMapper.toUserResponse(u);
    }

    @Override
    public UserResponse updateUser(UserUpdateRequest userCreateRequest, String id) {
    User user = userRepository.findUserById(id);
    if (user == null) {
        throw new UserNotFound("Not Found");
    }
    userMapper.updateUser(user, userCreateRequest);
    userRepository.save(user);
    return userMapper.toUserResponse(user);
    }

    @Override
    public void deleteUser(String id) {
    userRepository.deleteById(id);
    }

    @Override
    public UserResponse createUser(UserCreateRequest user) {
        User u = userRepository.findByUsername(user.getUsername());
        if (u != null) {
            throw new UsernameExist("Username " + user.getUsername() + " already exist");
        }
        PasswordEncoder p = new BCryptPasswordEncoder(10);
        User newUser = userMapper.toUser(user);
        newUser.setPassword(p.encode(user.getPassword()));
        User savedUser = userRepository.save(newUser);
        return userMapper.toUserResponse(savedUser);

    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(userMapper::toUserResponse).toList();
    }
}
