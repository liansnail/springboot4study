package com.study.springboot4study.repository;

import com.study.springboot4study.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
