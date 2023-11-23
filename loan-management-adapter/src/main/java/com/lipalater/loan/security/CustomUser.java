package com.lipalater.loan.security;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lombok.Getter;
import lombok.ToString;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Getter
@ToString
public class CustomUser implements UserDetails, CredentialsContainer {

    @Serial
    private static final long serialVersionUID = -723138483737966167L;

    private final Integer id;
    @Size(max = 255)
    private final String userName;
    @Size(max = 255)
    private final String firstName;
    @Size(max = 255)
    private final String lastName;
    @Size(max = 255)
    private final String email;
    @Size(max = 255)
    private String password;
    private final Integer officeId;
    private final String officeName;
    private final boolean accountNonExpired;
    private final boolean accountNonLocked;
    private final boolean credentialsNonExpired;
    private final boolean enabled;
    private final List<RoleDTO> roles;
    private final List<PermissionDTO> permissions;

    public CustomUser(User user) {
        this.id = user.getId();
        this.userName = user.getUserName();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.officeId = user.getOffice().getId();
        this.officeName = user.getOffice().getName();
        this.roles = new ArrayList<>();
        this.permissions = new ArrayList<>();
        this.accountNonExpired = true;
        this.accountNonLocked = user.isAccountNonLocked();
        this.credentialsNonExpired = true;
        this.enabled = user.isEnabled();
    }


    /**
     *
     */
    @Override
    public void eraseCredentials() {
        this.password = null;
    }

    /**
     * Returns the authorities granted to the user. Cannot return <code>null</code>.
     *
     * @return the authorities, sorted by natural key (never <code>null</code>)
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> grantedAuthorities = new ArrayList<>(1);
        SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("all");
        grantedAuthorities.add(simpleGrantedAuthority);
        return grantedAuthorities;
    }

    /**
     * Returns the username used to authenticate the user. Cannot return
     * <code>null</code>.
     *
     * @return the username (never <code>null</code>)
     */
    @Override
    public String getUsername() {
        return this.userName;
    }

    /**
     * Indicates whether the user's account has expired. An expired account cannot be
     * authenticated.
     *
     * @return <code>true</code> if the user's account is valid (ie non-expired),
     * <code>false</code> if no longer valid (ie expired)
     */
    @Override
    public boolean isAccountNonExpired() {
        return this.accountNonExpired;
    }

    /**
     * Indicates whether the user is locked or unlocked. A locked user cannot be
     * authenticated.
     *
     * @return <code>true</code> if the user is not locked, <code>false</code> otherwise
     */
    @Override
    public boolean isAccountNonLocked() {
        return this.accountNonLocked;
    }

    /**
     * Indicates whether the user's credentials (password) has expired. Expired
     * credentials prevent authentication.
     *
     * @return <code>true</code> if the user's credentials are valid (ie non-expired),
     * <code>false</code> if no longer valid (ie expired)
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return this.credentialsNonExpired;
    }

    /**
     * Indicates whether the user is enabled or disabled. A disabled user cannot be
     * authenticated.
     *
     * @return <code>true</code> if the user is enabled, <code>false</code> otherwise
     */
    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}
