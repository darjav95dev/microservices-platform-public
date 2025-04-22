package formacion.alten.cursoMicroservicios.auth.service;

import formacion.alten.cursoMicroservicios.auth.entity.User;
import formacion.alten.cursoMicroservicios.auth.repository.UserRepository;
import formacion.alten.cursoMicroservicios.auth.service.adapter.UserRequest;
import formacion.alten.cursoMicroservicios.auth.service.adapter.UserResponse;
import formacion.alten.cursoMicroservicios.auth.util.JwtUtil;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public UserResponse registerUser(UserRequest userRequest) {
        userRepository.findByUsername(userRequest.userName()).
                map( user -> {
                    throw new RuntimeException("User already exists");
                        });

            User user = User.builder()
                    .username(userRequest.userName())
                    .password(passwordEncoder.encode((userRequest.password())))
                    .roles(userRequest.roles())
                    .build();
            User savedUser = userRepository.save(user);
            return new UserResponse(savedUser.getUsername(), savedUser.getRoles());
        }

    @Override
    public UserResponse getUser(Long id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent()){
            return new UserResponse(user.get().getUsername(),user.get().getRoles());
        } else{
            throw new RuntimeException("User not found with id: " + id);
        }
    }

    @Override
    public Optional<UserResponse> getUserByUserName(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.map(value -> new UserResponse(value.getUsername(), value.getRoles()));
    }

    @Override
    public Optional<String> authenticateUser(UserRequest userRequest) throws Exception {
        Optional<UserResponse> userResponse = Optional.empty();
        Optional<User> user = userRepository.findByUsername(userRequest.userName());
        if(user.isPresent() && passwordEncoder.matches(userRequest.password(), user.get().getPassword())){
             return Optional.of(jwtUtil.generateToken(user.get().getUsername(), user.get().getRoles()));
        } else{
            throw new RuntimeException("Password Incorrect");
        }
    }

    @Override
    public void deleteUser(Long id) {

        Optional<User> user = userRepository.findById(id);
        if(user.isPresent()){
            User userDelete = user.get();
            userRepository.delete(userDelete);
        } else{
            throw new RuntimeException("User not found with id: " + id);
        }

    }

    @Override
    public Optional<UserResponse> updateUser(Long id, UserRequest user) {
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isPresent()){
            User userUpdate = userOptional.get();
            userUpdate.setUsername(user.userName());
            userUpdate.setPassword(passwordEncoder.encode(user.password()));
            userRepository.save(userUpdate);
        } else{
            throw new RuntimeException("User not found with id: " + id);
        }

        return Optional.of(new UserResponse(userOptional.get().getUsername(),userOptional.get().getRoles()));
    }

    @Override
    public Iterable<UserResponse> getUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map((user -> new UserResponse(user.getUsername(), user.getRoles())));
    }
}
