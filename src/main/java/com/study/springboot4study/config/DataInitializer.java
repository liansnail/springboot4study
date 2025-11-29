package com.study.springboot4study.config;

import com.study.springboot4study.domain.User;
import com.study.springboot4study.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository repository) {
        return args -> {
            repository.save(new User(null, "김철수", "chulsoo@example.com", "개발팀"));
            repository.save(new User(null, "이영희", "younghee@example.com", "디자인팀"));
            repository.save(new User(null, "박민수", "minsu@example.com", "마케팅팀"));
            repository.save(new User(null, "정수진", "sujin@example.com", "개발팀"));
            repository.save(new User(null, "John Doe", "john@example.com", "Engineering"));
        };
    }
}
