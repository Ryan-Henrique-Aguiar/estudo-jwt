package br.fai.lds.projetolds2026.controller;

import br.fai.lds.projetolds2026.domain.UserModel;
import br.fai.lds.projetolds2026.dto.AuthenticationDto;
import br.fai.lds.projetolds2026.ports_and_adapters.port.rest_controllers.AuthenticationRestController;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.security.AuthenticationService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Profile("jwt")
@RestController
@RequestMapping("/authenticate")
public class JwtAuthenticationController implements AuthenticationRestController {

    private final AuthenticationService authenticationService;

    public JwtAuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @Override
    public ResponseEntity<UserModel> authenticate(AuthenticationDto authenticationDto) {
        UserModel authenticatedUser = authenticationService.authenticate(authenticationDto.getEmail(), authenticationDto.getPassword());
        if (authenticatedUser == null) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        return ResponseEntity.ok(authenticatedUser);
    }
}
