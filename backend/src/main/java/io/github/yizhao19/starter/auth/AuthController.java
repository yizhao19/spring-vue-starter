package io.github.yizhao19.starter.auth;

import io.github.yizhao19.starter.common.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/** 登录：默认演示账号 admin / admin123；app.user.db-enabled=true 时走数据库用户。 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;
    private final io.github.yizhao19.starter.user.UserService userService;

    public AuthController(JwtService jwtService,
                          io.github.yizhao19.starter.user.UserService userService) {
        this.jwtService = jwtService;
        this.userService = userService;
    }

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {
    }

    @PostMapping("/login")
    public ApiResponse<Map<String, String>> login(@Valid @RequestBody LoginRequest request) {
        var roles = userService.authenticate(request.username(), request.password())
                .orElseThrow(() -> new IllegalArgumentException("用户名或密码错误"));
        return ApiResponse.ok(Map.of("token", jwtService.issue(request.username(), roles)));
    }
}
