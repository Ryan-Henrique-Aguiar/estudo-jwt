Segue seu texto original, apenas com correções de português, ortografia e nomenclatura técnica, sem adicionar conteúdo.

Escrita

# Roteiro de Estudo

Para estudar o projeto de LDS e a implementação do JWT, vamos seguir alguns passos.

Primeiro, vamos retroceder até o commit `feat: adição do security basic`. A partir dele, acompanharemos cada etapa por
meio dos commits, até finalizar a implementação do projeto com JWT.

## Commit: `feat: Iniciando implementação do jwt`

Antes de tudo, adicionar as dependências necessárias.

**1º** Alguns controllers de autenticação devem possuir perfis. No caso do `BasicAuthenticationRestController`,
adicionaremos o perfil `basics` para não conflitar com o controller que utiliza JWT.

**2º** Criar o controller `JwtAuthenticationRestController`, que receberá o perfil `jwt` e implementará uma interface
criada por nós mesmos: `implements AuthenticationRestController`.

**3º** Adicionar um Bean na `BasicSecurityConfiguration` para configurar o CORS do Spring Security, permitindo
requisições de uma determinada origem, métodos HTTP específicos e todos os tipos de headers.

Também configurar o `SecurityFilterChain`, que é um dos componentes mais importantes do Spring Security. Ele define como
as requisições HTTP serão tratadas em relação à segurança da aplicação.

java

```java

@Configuration
@EnableWebMvc
public class BasicSecurityConfiguration {

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration
    ) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
                List.of("http://localhost:4200")
        );

        configuration.setAllowedMethods(
                List.of(
                        "GET",
                        "POST",
                        "PUT",
                        "PATCH",
                        "DELETE",
                        "OPTIONS"
                )
        );

        configuration.setAllowedHeaders(List.of("*"));

        configuration.setExposedHeaders(
                List.of("Authorization")
        );

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    public SecurityFilterChain configure(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                // Cross-Site Request Forgery
                // Apenas desabilitar quando a API for stateless.
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers(
                                        "/swagger-ui/**",
                                        "/swagger-ui.html",
                                        "/v3/api-docs/**",
                                        "/api/authenticate",
                                        "/api/user/**"
                                ).permitAll()
                                .anyRequest().authenticated())
                .sessionManagement(
                        session ->
                                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .headers(
                        headers -> headers.frameOptions(HeadersConfigurer
                                .FrameOptionsConfig::sameOrigin)
                )
                .build();
    }
}
```

## Commit: `feat: Preparando o esqueleto do jwt`

**1º** Implementar a lógica no Controller, que buscará, por meio do Service, a entidade do usuário. Caso o e-mail e a
senha enviados pelo DTO correspondam a um usuário válido, retornar `HTTP 200 OK`; caso contrário, retornar
`HTTP 401 UNAUTHORIZED`.

**2º** Completar a lógica no Service `JwtAuthenticationService`, que está sendo chamado pelo Controller para acompanhar
o fluxo da requisição, e injetar a dependência do `UserService` para utilizar o método `getByEmail()`.