package practice.javal1.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import practice.javal1.dto.ApiResponse;
import practice.javal1.dto.request.user.UserCreateRequest;
import practice.javal1.dto.request.user.UserUpdateRequest;
import practice.javal1.dto.response.user.UserResponse;
import practice.javal1.entity.User;
import practice.javal1.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserServiceController {
    @Autowired
    private  UserService userService;

    @GetMapping()
    public ResponseEntity<List<UserResponse>> getUser() {
        List<UserResponse> u = userService.getAllUsers();
        return ResponseEntity.ok(u);
    }

    @PostMapping()
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreateRequest userCreateRequest) {
        UserResponse userResponse = userService.createUser(userCreateRequest);
        return new ResponseEntity<>(userResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@RequestParam String id) {
        UserResponse u = userService.getUser(id);
        return new ResponseEntity<>(u, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@Valid @RequestBody UserUpdateRequest userUpdateRequest,
                                                   @PathVariable String id) {
    UserResponse u = userService.updateUser(userUpdateRequest,id);
    return new ResponseEntity<>(u, HttpStatus.OK);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable String id) {
//    userService.deleteUser(id);
//    ApiResponse<Void> response = new ApiResponse<>(,"User deleted successfully");
//    return  ResponseEntity.ok(response);
//    }
}
