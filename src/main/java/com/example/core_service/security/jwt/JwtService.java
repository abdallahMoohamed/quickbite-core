package com.example.core_service.security.jwt;

import com.example.core_service.security.custom_user.CustomUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Date;


@Service
public class JwtService {
    private final PrivateKey privateKey;
    private final PublicKey publicKey;

    private final long accessTokenExpiration;
    private final long refreshTokenExpiration;

    private static final String TOKEN_TYPE_CLAIM = "tokenType";
    private static final String ACCESS_TOKEN = "ACCESS";
    private static final String REFRESH_TOKEN = "REFRESH";

    public JwtService(
            @Value("${security.jwt.access-expiration}") long accessTokenExpiration,
            @Value("${security.jwt.refresh-expiration}") long refreshTokenExpiration,
            KeyPair jwtKeyPair
    ) {
        this.accessTokenExpiration = accessTokenExpiration;
        this.refreshTokenExpiration = refreshTokenExpiration;

        this.publicKey = jwtKeyPair.getPublic();
        this.privateKey = jwtKeyPair.getPrivate();
    }

    // Generate Access Token
    public String generateAccessToken(CustomUserDetails userDetails) {
        return generateToken(userDetails, ACCESS_TOKEN, accessTokenExpiration);
    }

    // Generate Refresh Token
    public String generateRefreshToken(CustomUserDetails userDetails) {
        return generateToken(userDetails, REFRESH_TOKEN, refreshTokenExpiration);
    }

    // Generate Token Helper
    private String generateToken(CustomUserDetails userDetails, String tokenType, long expiration) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expiration);

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("userId", userDetails.getId())
                .claim(TOKEN_TYPE_CLAIM, tokenType)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(privateKey, Jwts.SIG.RS256)
                .compact();
    }


    // Extract Username
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    // Extract Claims
    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


    // Validate Access Token
    public boolean isAccessTokenValid(String token, UserDetails userDetails) {
        return isTokenValid(token, userDetails, ACCESS_TOKEN);
    }

    // Validate Refresh Token
    public boolean isRefreshTokenValid(String token, UserDetails userDetails) {
        return isTokenValid(token, userDetails, REFRESH_TOKEN);
    }

    // Validate Token Helper
    public boolean isTokenValid(String token, UserDetails userDetails, String targetTokenType) {
        try {
            Claims claims = extractClaims(token);

            String username = claims.getSubject();
            String tokenType = claims.get(TOKEN_TYPE_CLAIM, String.class);

            return username.equals(userDetails.getUsername())
                    && targetTokenType.equals(tokenType)
                    && claims.getExpiration().after(new Date());

        } catch (Exception e) {
            return false;
        }
    }
}
