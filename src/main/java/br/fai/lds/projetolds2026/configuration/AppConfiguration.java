package br.fai.lds.projetolds2026.configuration;

import br.fai.lds.projetolds2026.ports_and_adapters.adapter.dao.user.UserFakeDaoAdapter;
import br.fai.lds.projetolds2026.ports_and_adapters.adapter.dao.user.UserPostgresDaoAdapter;
import br.fai.lds.projetolds2026.ports_and_adapters.port.dao.user.UserDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.sql.Connection;

@Configuration
public class AppConfiguration {


    @Bean
    public UserDao getUserFakeDao() {
        return new UserFakeDaoAdapter();
    }

    @Bean
    @Primary
    public UserDao getUserPostgresDao(final Connection connection) {

        return new UserPostgresDaoAdapter(connection);
    }
}
