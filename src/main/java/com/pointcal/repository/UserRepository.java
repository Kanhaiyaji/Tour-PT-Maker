package com.pointcal.repository;

import com.pointcal.entity.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findAllByOrderByTotalPointsDesc();
}
