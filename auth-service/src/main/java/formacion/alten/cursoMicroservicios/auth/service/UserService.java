package formacion.alten.cursoMicroservicios.auth.service;

import formacion.alten.cursoMicroservicios.auth.service.adapter.UserRequest;
import formacion.alten.cursoMicroservicios.auth.service.adapter.UserResponse;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {

    UserResponse registerUser(UserRequest userRequest);

    UserResponse getUser(Long id);

    Optional<UserResponse> getUserByUserName(String username);

    Optional<String> authenticateUser(UserRequest userRequest) throws Exception;

    void deleteUser(Long id);

    Optional <UserResponse> updateUser(Long id, UserRequest user);

    Iterable<UserResponse> getUsers(Pageable pageable);
}
