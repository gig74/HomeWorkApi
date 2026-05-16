package ru.productstar.api.model;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

public enum Authorities {

    LIBRARIAN_AUTHORITY(new SimpleGrantedAuthority("PERM_LIBRARIAN")),
    READER_AUTHORITY (new SimpleGrantedAuthority("PERM_READER")) ;

    SimpleGrantedAuthority simpleGrantedAuthority;

    Authorities(SimpleGrantedAuthority simpleGrantedAuthority) {
        this.simpleGrantedAuthority = simpleGrantedAuthority;
    }

    public SimpleGrantedAuthority getAuthority() {
        return simpleGrantedAuthority;
    }

}
