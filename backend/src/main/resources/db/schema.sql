CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(64) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    roles VARCHAR(255) NOT NULL DEFAULT 'USER'
);
-- 初始管理员：密码 admin123 的 BCrypt 哈希，生产环境务必修改
INSERT IGNORE INTO sys_user (username, password_hash, roles)
VALUES ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN');
