package br.fai.lds.projetolds2026.ports_and_adapters.adapter.service.security;

import br.fai.lds.projetolds2026.domain.UserModel;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.security.AuthenticationService;
import org.springframework.security.crypto.password.PasswordEncoder;

public class JwtAuthenticationServiceAdapter implements AuthenticationService {

    private final PasswordEncoder passwordEncoder;

    public JwtAuthenticationServiceAdapter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

//    private final AuthenticationService authenticationService;
//
//    public JwtAuthenticationServiceAdapter(AuthenticationService authenticationService) {
//        this.authenticationService = authenticationService;
//    }

    @Override
    public UserModel authenticate(String email, String password) {
        System.out.println("antenticacao com jwt");
        return null;
    }
}
