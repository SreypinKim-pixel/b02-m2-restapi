
package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.mapper.UseMapper;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UseMapper userMapper;

    // Create user using DTO
    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {

        // Map DTO to entity
        User user = userMapper
                .mapUserCreateRequestToUser(userCreateRequest);

        // Use the second create method
        return create(user);
    }

    // Create new user using Entity
    @Override
    public UserResponse create(User user) {

        // Make sure this is a new user
        user.setId(null);

        // Set active status
        user.setIsActive(true);

        // Save into database
        User savedUser = userRepository.save(user);

        // Return response DTO
        return userMapper.userToUserResponse(savedUser);
    }

    // Get all users with pagination
    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::userToUserResponse);
    }

    // Get all users
    @Override
    public List<UserResponse> getAll() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserResponse)
                .toList();
    }

    // Get user by ID
    @Override
    public UserResponse getById(UUID id) {

        return userRepository.findById(id)
                .map(userMapper::userToUserResponse)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        ));
    }

    // Delete user
    @Override
    public void deleteById(UUID id) {

        userRepository.deleteById(id);
    }
}
