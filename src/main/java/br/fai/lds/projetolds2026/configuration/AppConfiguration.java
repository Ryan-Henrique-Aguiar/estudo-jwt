package br.fai.lds.projetolds2026.configuration;

import br.fai.lds.projetolds2026.ports_and_adapters.adapter.dao.user.UserFakeDaoAdapter;
import br.fai.lds.projetolds2026.ports_and_adapters.adapter.dao.user.UserPostgresDaoAdapter;
import br.fai.lds.projetolds2026.ports_and_adapters.adapter.service.security.BasicAuthenticationServiceAdapter;

import br.fai.lds.projetolds2026.ports_and_adapters.adapter.service.security.JwtAuthenticationServiceAdapter;
import br.fai.lds.projetolds2026.ports_and_adapters.port.dao.user.UserDao;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.security.AuthenticationService;
import br.fai.lds.projetolds2026.ports_and_adapters.port.service.user.UserService;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.sql.Connection;
import java.util.Arrays;

import static java.awt.SystemColor.info;

@Configuration
public class AppConfiguration {

    private final Environment environment;

    public AppConfiguration(Environment environment) {
        this.environment = environment;

        System.out.println("------------");
        System.out.println("Active Profile: " + Arrays.toString(environment.getActiveProfiles()));
        System.out.println("------------");
    }


    @Bean
    public UserDao getUserFakeDao() {
        return new UserFakeDaoAdapter();
    }

    @Bean
    @Primary
    public UserDao getUserPostgresDao(final Connection connection) {

        return new UserPostgresDaoAdapter(connection);
    }

    @Profile("basic")
    @Bean
    public AuthenticationService basicAuthenticationService(final UserService userService, final PasswordEncoder passwordEncoder) {
        return new BasicAuthenticationServiceAdapter(userService, passwordEncoder);
    }
    // Injeção de dependencia: Garante a troca de quem tem responsabilidade sobre uma funcionalidade, no caso há a possibilidade de escolha de qual classe Service
    // ira representar o controoler autenticate.

    @Profile("jwt")
    @Bean
    public AuthenticationService jwtAuthenticationService(final UserService userService, final PasswordEncoder passwordEncoder) {
        return new JwtAuthenticationServiceAdapter(passwordEncoder, userService);

    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    /*
    Para Acessar a URL do swagger, digite no navegador:
    - localhost:8080/swagger-ui.html
    * Observação: 8080 é a porta, caso voce esteja usando ua diferente, apenas na URL
     */
    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI().info(new Info().title("lds").version("0.0.1").description("Backend LDS 2026"));
    }

}
