package br.fai.lds.projetolds2026.ports_and_adapters.adapter.service.security;

import br.fai.lds.projetolds2026.domain.UserModel;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.security.AuthenticationService;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.user.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class JwtAuthenticationServiceAdapter implements AuthenticationService {

    private final PasswordEncoder passwordEncoder;
    private final UserService userService;

    public JwtAuthenticationServiceAdapter(PasswordEncoder passwordEncoder, UserService userService) {
        this.passwordEncoder = passwordEncoder;
        this.userService = userService;
    }
    

    @Override
    public UserModel authenticate(String email, String password) {
        System.out.println("antenticacao com jwt");
        final UserModel userModel = userService.findByEmail(email);
        if (userModel == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        if (!passwordEncoder.matches(password, userModel.getPassword())) {
            throw new RuntimeException("Crendenciais Inválidas");
        }

        return userModel;
    }
}
