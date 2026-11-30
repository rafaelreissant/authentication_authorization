package com.example.identification.secure;

import com.example.identification.model.UserModel;
import lombok.Getter;
import org.jspecify.annotations.Nullable;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.stream.Collectors;

@Getter
public class CustomAuthentication implements Authentication {

    private final UserModel userModel;

    public CustomAuthentication(UserModel userModel) {
        this.userModel = userModel;
    }

    @Override
    public Collection<GrantedAuthority> getAuthorities() {
        return this.userModel
                .getRoles()
                .stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    @Override
    public @Nullable Object getCredentials() {
        return null;
    }

    @Override
    public @Nullable Object getDetails() {
        return userModel;
    }

    @Override
    public @Nullable Object getPrincipal() {
        return userModel;
    }

    @Override
    public boolean isAuthenticated() {
        return true;
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {

    }

    @Override
    public String getName() {
        return userModel.getName();
    }
}
