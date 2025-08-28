package kaua.modeloprojetofinal.users.services;

import jakarta.persistence.EntityNotFoundException;
import kaua.modeloprojetofinal.users.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import kaua.modeloprojetofinal.users.dto.UserUpdateEmailDTO;
import kaua.modeloprojetofinal.users.dto.UserUpdateNameDTO;
import kaua.modeloprojetofinal.users.entities.User;

@Service
@RequiredArgsConstructor
public class UserUpdateService {

    private final UserRepository userRepository;

    public void updateEmail(Long id, UserUpdateEmailDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        user.setEmail(dto.email());
        userRepository.save(user);
    }

    public void updateName(Long id, UserUpdateNameDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("User not found"));
        user.setName(dto.name());
        userRepository.save(user);
    }
}
