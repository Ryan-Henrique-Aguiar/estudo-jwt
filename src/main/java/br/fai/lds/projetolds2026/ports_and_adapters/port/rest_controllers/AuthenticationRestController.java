package br.fai.lds.projetolds2026.ports_and_adapters.port.rest_controllers;

import br.fai.lds.projetolds2026.domain.UserModel;
import br.fai.lds.projetolds2026.dto.AuthenticationDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthenticationRestController {

    @PostMapping
    ResponseEntity<UserModel> authenticate(@RequestBody final AuthenticationDto authenticationDto);
}
