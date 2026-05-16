package ru.productstar.api.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import ru.productstar.api.model.Authorities;
import ru.productstar.api.model.User;
import ru.productstar.api.model.CustomUserDetails;

import java.util.Set;

public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        Set<SimpleGrantedAuthority> authoritySet;
        if (user.getIsAdmin()) {
            authoritySet = Set.of(Authorities.LIBRARIAN_AUTHORITY.getAuthority(), Authorities.READER_AUTHORITY.getAuthority());
        } else {
            authoritySet = Set.of(Authorities.READER_AUTHORITY.getAuthority());
        }

        return new CustomUserDetails(user.getUsername(), user.getHashPassword(), authoritySet);
    }
}
