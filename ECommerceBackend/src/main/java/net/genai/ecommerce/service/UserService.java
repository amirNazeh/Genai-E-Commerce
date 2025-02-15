package net.genai.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import net.genai.ecommerce.model.User;
import net.genai.ecommerce.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser() {
        User user = new User();
        User newUser = userRepository.save(user);
        return newUser;

    }
}
