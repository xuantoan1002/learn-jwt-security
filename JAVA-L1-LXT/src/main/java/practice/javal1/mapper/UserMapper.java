package practice.javal1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import practice.javal1.dto.request.user.UserCreateRequest;
import practice.javal1.dto.request.user.UserUpdateRequest;
import practice.javal1.dto.response.user.UserResponse;
import practice.javal1.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateRequest request);

    @Mapping(target = "password", source = "password") // explicit mapping
    UserResponse toUserResponse(User user);

//    @Mapping(target = "roles", ignore = true)
//    @Mapping(target = "dob", ignore = true)

    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
