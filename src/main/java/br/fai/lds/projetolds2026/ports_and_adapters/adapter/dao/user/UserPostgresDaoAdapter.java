package br.fai.lds.projetolds2026.ports_and_adapters.adapter.dao.user;

import br.fai.lds.projetolds2026.domain.UserModel;
import br.fai.lds.projetolds2026.ports_and_adapters.port.dao.user.UserDao;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;


public class UserPostgresDaoAdapter implements UserDao {
    @Override
    public int add(UserModel entity) {
        return 0;
    }

    @Override
    public void remove(int id) {

    }

    @Override
    public UserModel readyById(int id) {

        UserModel entity3 = new UserModel();
        entity3.setId(2);
        entity3.setEmail("toninho@gmail.com");
        entity3.setFullname("Toninho Toninhus");
        entity3.setPassword("456789");

        return entity3;
    }

    @Override
    public List<UserModel> readAll() {
        return List.of();
    }

    @Override
    public void updateInformation(int id, UserModel entity) {

    }

    @Override
    public UserModel readByEmail(String email) {
        return null;
    }

    @Override
    public boolean updatePassword(int id, String password) {
        return false;
    }
}
