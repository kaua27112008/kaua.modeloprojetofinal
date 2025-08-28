package kaua.modeloprojetofinal.users.services;

import kaua.modeloprojetofinal.users.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import kaua.modeloprojetofinal.users.dto.UserCreateDTO;
import kaua.modeloprojetofinal.users.dto.UserResponseDTO;
import kaua.modeloprojetofinal.users.entities.User;
import kaua.modeloprojetofinal.users.services.UserMapper.UserMapper;

@Service
@RequiredArgsConstructor
public class UserCreateService {

    private final UserRepository userRepository;

    public UserResponseDTO createUser(UserCreateDTO dto) {
        User user = UserMapper.toEntity(dto);
        return UserMapper.toResponseDTO(userRepository.save(user));
    }
}
