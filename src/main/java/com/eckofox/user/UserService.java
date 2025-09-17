package com.eckofox.user;

import com.eckofox.security.JWTService;
import com.eckofox.security.PasswordConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.security.auth.login.LoginException;


@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordConfig passwordConfig;
    private final JWTService jwtService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }

    /**
     * checks password, creates a user and saves it to repository
     * @param dto of a future user
     * @param confirmPassword string to be checked user has repeated the password correctly
     * @return User DTO (i.e password is not returned)
     * @throws IllegalArgumentException due to checkPassword function.
     */
    public UserDTO  createUser(UserPasswordDTO dto) throws IllegalArgumentException {
        checkPassword(dto.getPassword(), dto.getConfirmPassword());

        var user = new User(
                dto.getUsername(),
                dto.getFirstName(),
                dto.getLastName(),
                dto.getPassword()
        );

        userRepository.save(user);

        return UserDTO.fromUser(user);
    }

    /**
     * check for username in database through repository, then checks password given matches password in database
     * @param dto
     * @return token
     * @throws LoginException message are the same but exception differs for trained eyes
     * @throws IllegalAccessException message are the same but exception differs for trained eyes
     */
    public String login(UserPasswordDTO dto) throws LoginException, IllegalAccessException {
        var user = userRepository.findByUsername(dto.getUsername()).orElseThrow(() -> new LoginException("Unable to login."));
        if (passwordConfig.passwordEncoder().matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalAccessException("Unable to login.");
        }
        return jwtService.generateToken(user.getUserId());
    }

    /**
     * checks that two strings are the same and either throws exceptions or returns true
     * @param password
     * @param confirmPassword
     * @return true (or throws exception)
     */
    public boolean checkPassword (String password, String confirmPassword) throws IllegalArgumentException {
        if (!password.equals(confirmPassword)) {
            throw new IllegalArgumentException("Passwords do not match.");
        }

        if (password.length() < 5 && !password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Password must contain: \n 5 Characters,\n 1 upper-case letter, \n 1 number.");
        };

        return true;
    }
}