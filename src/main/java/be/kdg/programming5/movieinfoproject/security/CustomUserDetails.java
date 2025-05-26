package be.kdg.programming5.movieinfoproject.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class CustomUserDetails extends User {
    private final int userId;

    // used ? extends because it also accepts subclasses of GrantedAuthority too
    // for instance “I only accept a collection of apples.” & “I accept a collection of any kind of fruit that is an apple or derived from it, like Granny Smith, Fuji, etc.”
    // thats the difference between Collection<GrantedAuthority> and Collection<? extends GrantedAuthority> respectively.
    public CustomUserDetails(String username, String password, Collection<? extends GrantedAuthority> authorities, int userId) {
        super(username, password, authorities);
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }
}
