package io.github.yizhao19.starter.user;

import java.util.List;
import java.util.Optional;

/** 用户校验：返回该用户的角色列表，校验失败返回空。 */
public interface UserService {

    Optional<List<String>> authenticate(String username, String password);
}
