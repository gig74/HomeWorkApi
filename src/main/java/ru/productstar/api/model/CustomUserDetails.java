package ru.productstar.api.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;

public class CustomUserDetails implements UserDetails {
    private  String username;
    private String password;
    private Set<SimpleGrantedAuthority> authorities;

    public CustomUserDetails(String username, String password, Set<SimpleGrantedAuthority> authorities) {
        this.username = username;
        this.password = password;
        this.authorities = authorities;
    }

    @Override
    public boolean isAccountNonExpired() { // срок действия учетной записи еще не истек
        return true;
    }

    @Override
    public boolean isAccountNonLocked() { // не заблокирован
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() { // срок действия полномочий еще не истек
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() { // существует
        return true;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    public boolean hasPermission(String permission) {
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(permission);
        return authorities.contains(authority);
    }
}
