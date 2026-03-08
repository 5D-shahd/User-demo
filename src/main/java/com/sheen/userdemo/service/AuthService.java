package com.sheen.userdemo.service;

import com.sheen.userdemo.dto.AuthResponse;
import com.sheen.userdemo.exception.InvalidCredentialsException;
import com.sheen.userdemo.exception.UserAlreadyExistException;
import com.sheen.userdemo.model.RefreshToken;
import com.sheen.userdemo.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserService userService;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse register(String email, String password) {
        // if user with the same email exist
        if (userService.existByEmail(email)) {
            throw new UserAlreadyExistException(email);
        }
        // hash password
        String hashedPassword = passwordEncoder.encode(password);

        // create user
        User user = userService.create(email, hashedPassword);

        // generate tokens
        String accessToken = jwtService.generateAccessToken(email);
        String refreshToken = jwtService.generateRefreshToken(email);

        // TODO create -> store ref token
        refreshTokenService.create(user, refreshToken);

        return new AuthResponse(accessToken, refreshToken);
    }

    public AuthResponse login(String email, String password) {
        // if user exists
        User user = userService.findByEmail(email);
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        //delete all previous refresh tokens
        refreshTokenService.deleteAllByUser(user);

        String accessToken = jwtService.generateAccessToken(email);
        String refreshToken = jwtService.generateRefreshToken(email);

        // TODO create -> store ref token
        refreshTokenService.create(user, refreshToken);

        return new AuthResponse(accessToken, refreshToken);
    }

    // TODO logout logic (deleting or revoking currently used ref token)
    public void logout(RefreshToken refToken) {
        refreshTokenService.delete(refToken);
    }

    // TODO refresh logic (by using refresh token generate new access token and ref token)
    public AuthResponse refresh(String refToken) {
        // find stored token
        RefreshToken stored = refreshTokenService.getValidTokenFromStorage(refToken);
        User user = stored.getUser();

        // generate new tokens
        String newAccessToken = jwtService.generateAccessToken(user.getEmail());
        String newRefreshToken = jwtService.generateRefreshToken(user.getEmail());

        refreshTokenService.create(user, newRefreshToken);

        // delete old ref token
        refreshTokenService.delete(stored);

        return new AuthResponse(newAccessToken, newRefreshToken);
    }
}
