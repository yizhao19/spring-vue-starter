/**
 * RBAC 动态菜单：菜单项声明所需角色，按 JWT 中的 roles 过滤后渲染。
 * 与后端令牌 claims 对应：roles 为逗号分隔字符串。
 */
export const menuItems = [
  { path: '/dashboard', title: '工作台', roles: ['ADMIN', 'USER'] },
  { path: '/users', title: '用户管理', roles: ['ADMIN'] },
  { path: '/settings', title: '系统设置', roles: ['ADMIN'] }
]

export function rolesFromToken(token) {
  try {
    const payload = JSON.parse(atob(token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/')))
    return payload.roles ? payload.roles.split(',') : []
  } catch {
    return []
  }
}

export function visibleMenu(token) {
  const roles = rolesFromToken(token)
  return menuItems.filter((item) => item.roles.some((role) => roles.includes(role)))
}
