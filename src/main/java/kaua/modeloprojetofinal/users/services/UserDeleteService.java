package kaua.modeloprojetofinal.users.services;

import jakarta.persistence.EntityNotFoundException;
import kaua.modeloprojetofinal.users.entities.User;
import kaua.modeloprojetofinal.users.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDeleteService {

    private final UserRepository userRepository;

    public void deleteUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        userRepository.delete(user);
    }
}
