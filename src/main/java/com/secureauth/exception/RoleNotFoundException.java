package com.secureauth.exception;

public class RoleNotFoundException extends ResourceNotFoundException {

    public RoleNotFoundException(String roleName) {
        super("Role", "name", roleName);
    }

    public RoleNotFoundException(Long roleId) {
        super("Role", "id", roleId);
    }
}
