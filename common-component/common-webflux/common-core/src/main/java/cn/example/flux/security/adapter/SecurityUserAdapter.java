package cn.example.flux.security.adapter;

import java.util.Collection;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SecurityUserAdapter implements UserDetails {
    @Getter
    private final LoginUser loginUser;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return loginUser.getPermissions().stream()
                .map(SimpleGrantedAuthority::new).collect(Collectors.toList());
    }
    @Override
    public String getPassword() { return loginUser.getPassword(); }
    @Override
    public String getUsername() { return loginUser.getUsername(); }
    @Override
    public boolean isEnabled() { return Objects.equals(loginUser.getStatus(), 0); }
    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
}

