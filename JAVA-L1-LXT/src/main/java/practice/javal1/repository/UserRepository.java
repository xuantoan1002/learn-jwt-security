package practice.javal1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import practice.javal1.dto.response.user.UserResponse;
import practice.javal1.entity.User;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, String> {
    User findByUsername(String username);
    User findUserById(String id);
//    @Query("SELECT u FROM User u")
//    List<UserResponse> getAllUsers();
}
