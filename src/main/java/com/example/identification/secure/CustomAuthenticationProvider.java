package com.example.identification.secure;

import com.example.identification.model.UserModel;
import com.example.identification.service.UserService;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public CustomAuthenticationProvider(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String login = authentication.getName();
        String wrotePassword = authentication.getCredentials().toString();

        UserModel userFound = userService.getByLogin(login);

        if (userFound == null){
            throw new UsernameNotFoundException("user not found");
        }

        String passwordEncript = userFound.getPassword();

        boolean passwordRight = passwordEncoder.matches(wrotePassword, passwordEncript);

        if (passwordRight){
            return new CustomAuthentication(userFound);
        }

        throw new UsernameNotFoundException("user not found");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.isAssignableFrom(UsernamePasswordAuthenticationToken.class);
    }
}
