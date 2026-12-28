package io.github.yizhao19.starter.health;

import io.github.yizhao19.starter.common.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<Map<String, String>> health() {
        return ApiResponse.ok(Map.of("status", "up"));
    }

    /** 需登录后访问的示例接口，验证 JWT 链路是否通畅。 */
    @GetMapping("/profile")
    public ApiResponse<Map<String, String>> profile() {
        return ApiResponse.ok(Map.of("username", "admin", "role", "ADMIN"));
    }
}
