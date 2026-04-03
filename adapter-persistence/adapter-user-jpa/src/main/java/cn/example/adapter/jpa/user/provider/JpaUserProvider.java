package cn.example.adapter.jpa.user.provider;

import java.util.HashSet;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.stereotype.Service;

import cn.example.adapter.jpa.user.entity.User;
import cn.example.adapter.jpa.user.repository.UserRepository;
import cn.example.core.user.provider.UserProvider;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@ConditionalOnClass(EntityManager.class)
public class JpaUserProvider implements UserProvider {
    private final UserRepository userRepository;

    @Override
    public LoginUser loadUser(String username) {
        User user = userRepository.findByUserName(username);
        if (user == null) return null;

        LoginUser u = new LoginUser();
        u.setId(user.getId());
        u.setUsername(user.getUserName());
        u.setPassword(user.getPasswordHash());

        u.setPermissions(new HashSet<>());

        return u;
    }
}
