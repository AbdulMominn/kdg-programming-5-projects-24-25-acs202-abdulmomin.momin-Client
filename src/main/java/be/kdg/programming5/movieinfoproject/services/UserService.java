package be.kdg.programming5.movieinfoproject.services;

import be.kdg.programming5.movieinfoproject.domain.User;
import be.kdg.programming5.movieinfoproject.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(User user) {
        userRepository.save(user);
    }
}
