package io.github.yizhao19.starter.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/** 数据库用户实现：MyBatis-Plus 查询 + BCrypt 密码校验。app.user.db-enabled=true 时启用。 */
@Service
@ConditionalOnProperty(name = "app.user.db-enabled", havingValue = "true")
public class DbUserService implements UserService {

    private final UserMapper userMapper;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public DbUserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public Optional<List<String>> authenticate(String username, String password) {
        User user = userMapper.selectOne(
                new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (user == null || !encoder.matches(password, user.getPasswordHash())) {
            return Optional.empty();
        }
        return Optional.of(Arrays.stream(user.getRoles().split(",")).map(String::trim).toList());
    }
}
