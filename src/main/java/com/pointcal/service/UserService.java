package com.pointcal.service;

import com.pointcal.dto.UserCreateRequest;
import com.pointcal.dto.UserResponse;
import com.pointcal.entity.User;
import com.pointcal.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserResponse(user.getId(), user.getName(), user.getTotalPoints()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getLeaderboard() {
        return userRepository.findAllByOrderByTotalPointsDesc().stream()
                .map(user -> new UserResponse(user.getId(), user.getName(), user.getTotalPoints()))
                .collect(Collectors.toList());
    }

    @Transactional
    public UserResponse createUser(UserCreateRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setTotalPoints(0);
        User saved = userRepository.save(user);
        return new UserResponse(saved.getId(), saved.getName(), saved.getTotalPoints());
    }

    @Transactional(readOnly = true)
    public User getUserEntity(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
