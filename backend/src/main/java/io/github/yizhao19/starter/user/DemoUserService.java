package io.github.yizhao19.starter.user;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/** 演示账号实现（默认）：admin / admin123，角色 ADMIN。启用数据库后自动让位。 */
@Service
@ConditionalOnProperty(name = "app.user.db-enabled", havingValue = "false", matchIfMissing = true)
public class DemoUserService implements UserService {

    @Override
    public Optional<List<String>> authenticate(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return Optional.of(List.of("ADMIN"));
        }
        return Optional.empty();
    }
}
