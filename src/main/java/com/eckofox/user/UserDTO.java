package com.eckofox.user;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private UUID userId;
    private String username;
    private String firstName;
    private String lastName;
    private String openIDConnectID;
    private String openIDConnectProvider;

    public static UserDTO fromUser(User user) {
        return new UserDTO(
                user.getUserId(),
                user.getUsername(),
                user.getFirstName(),
                user.getLastName(),
                user.getOpenIDConnectID(),
                user.getOpenIDConnectProvider()
        );
    }
}
