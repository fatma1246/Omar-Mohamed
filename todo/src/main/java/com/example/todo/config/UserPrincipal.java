package com.example.todo.config;

import com.example.todo.entities.User;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
@Data
public class UserPrincipal implements UserDetails {

    private Long id;
    private String email;
    private String password;


    // Constructor that maps your JPA User entity to the Security Principal
    public static UserPrincipal create(User user) {
        UserPrincipal principal = new UserPrincipal();
        principal.id = user.getId();
        principal.email = user.getEmail();
        principal.password = user.getPassword();
        return principal;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(); // Return the user's roles/permissions
    }

    @Override
    public String getPassword() {
        return this.password; // MUST return the actual password!
    }

    @Override
    public String getUsername() {
        return this.email; // MUST return the unique identifier (email)
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }


    // ... Implementation of all UserDetails methods (getAuthorities, getPassword, etc.) ...
}

