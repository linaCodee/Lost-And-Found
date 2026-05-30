package wp.finki.ukim.mk.lost_and_found.model.enums;

import org.springframework.security.core.GrantedAuthority;

public enum Role implements GrantedAuthority {
    Role_USER, ROLE_ADMIN;

    @Override
    public String getAuthority() {
        return name();
    }
}
