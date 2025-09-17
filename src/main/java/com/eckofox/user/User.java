package com.eckofox.user;

import com.eckofox.ImageFile.ImageFile;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity(name= "app_user")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    private UUID userId;

    @Column(unique = true)
    private String username;

    @Column
    private String firstName;

    @Column
    private String lastName;

    @Column
    private String password;

    @Column
    private String openIDConnectID = null;

    @Column
    private String openIDConnectProvider = null;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private ImageFile userImage;

    public User(String username, String firstName, String lastName, String password) {
        this.userId = UUID.randomUUID();
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
    }

    public User(String username, String openIDConnectID, String openIDConnectProvider) {
        this.userId = UUID.randomUUID();
        this.username = username;
        this.openIDConnectID = openIDConnectID;
        this.openIDConnectProvider = openIDConnectProvider;
    }

    public User(UUID userId, String username, String openIDConnectID, String openIDConnectProvider) {
        this.userId = userId;
        this.username = username;
        this.openIDConnectID = openIDConnectID;
        this.openIDConnectProvider = openIDConnectProvider;
    }

    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }
}
