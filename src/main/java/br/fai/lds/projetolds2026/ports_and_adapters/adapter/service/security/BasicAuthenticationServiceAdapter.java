package br.fai.lds.projetolds2026.ports_and_adapters.adapter.service.security;

import br.fai.lds.projetolds2026.domain.UserModel;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.security.AuthenticationService;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.user.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;


public class BasicAuthenticationServiceAdapter implements AuthenticationService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public BasicAuthenticationServiceAdapter(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserModel authenticate(String email, String password) {
        if (email == null || email.isEmpty()) {
            return null;
        }
        UserModel user = userService.findByEmail(email);

        if (user == null) {
            return null;
        }
        //If Usado para autenticação sem criptografia
//        if (user.getPassword().equals(password)) {
//            return user;
//        }
        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }

        return null;

    }
}
