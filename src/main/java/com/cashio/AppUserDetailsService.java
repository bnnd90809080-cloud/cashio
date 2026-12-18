package com.cashio.config;

import com.cashio.user.AppUser;
import com.cashio.user.AppUserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.authentication.DisabledException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppUserDetailsService
        implements UserDetailsService {

    private final AppUserRepository repository;

    public AppUserDetailsService(
            AppUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        AppUser user = repository.findByEmail(email)
            .orElseThrow(() ->
                new UsernameNotFoundException(email));

        if (!"ACTIVE".equals(user.getStatus())) {
            throw new DisabledException("Account disabled");
        }

        return new User(
            user.getEmail(),
            user.getPassword(),
            List.of(new SimpleGrantedAuthority(
                "ROLE_" + user.getRole()))
        );
    }
}
