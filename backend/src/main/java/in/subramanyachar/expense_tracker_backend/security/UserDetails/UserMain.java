package in.subramanyachar.expense_tracker_backend.security.UserDetails;

import in.subramanyachar.expense_tracker_backend.model.MainUserModel;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class UserMain implements UserDetails {

    private final MainUserModel mainUserModel;

    public UserMain(MainUserModel mainUserModel){
        this.mainUserModel = mainUserModel;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority("USER"));
    }

    @Override
    public String getPassword() {
        return mainUserModel.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return mainUserModel.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }


    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }


    @Override
    public boolean isEnabled() {
        return true;
    }
}
