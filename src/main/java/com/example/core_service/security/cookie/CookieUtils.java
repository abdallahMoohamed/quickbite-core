package com.example.core_service.security.cookie;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Optional;

@Component
public class CookieUtils {

    private static final String ACCESS_TOKEN = "access_token";
    private static final String REFRESH_TOKEN = "refresh_token";

    private static final String PATH = "/";
    private static final String SAME_SITE = "Lax";

    @Value("${JWT_ACCESS_EXPIRATION}")
    private long ACCESS_TOKEN_MAX_AGE;
    @Value("${JWT_REFRESH_EXPIRATION}")
    private long REFRESH_TOKEN_MAX_AGE;

    // Set access and refresh token cookies
    public void setAuthCookies(HttpServletResponse response, String accessToken, String refreshToken) {
        addCookie(response, ACCESS_TOKEN, accessToken, ACCESS_TOKEN_MAX_AGE);
        addCookie(response, REFRESH_TOKEN, refreshToken, REFRESH_TOKEN_MAX_AGE);
    }

    // Set Access Token Cookie
    public void setAccessToken(HttpServletResponse response, String accessToken) {
        addCookie(response, ACCESS_TOKEN, accessToken, ACCESS_TOKEN_MAX_AGE);
    }

    // Add a cookie
    private void addCookie(
            HttpServletResponse response,
            String name,
            String value,
            long maxAge
    ) {
        ResponseCookie cookie = ResponseCookie
                .from(name, value)
                .httpOnly(true)
                .secure(true)
                .path(PATH)
                .sameSite(SAME_SITE)
                .maxAge(maxAge)
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    // Get a cookie by name
    private Optional<String> getCookie(HttpServletRequest request, String name) {
        if (request.getCookies() == null) {
            return Optional.empty();
        }

        return Arrays.stream(request.getCookies())
                .filter(cookie -> name.equals(cookie.getName()))
                .map(Cookie::getValue)
                .findFirst();
    }

    // Get access token
    public Optional<String> getAccessToken(HttpServletRequest request) {
        return getCookie(request, ACCESS_TOKEN);
    }

    // Get refresh token
    public Optional<String> getRefreshToken(HttpServletRequest request) {
        return getCookie(request, REFRESH_TOKEN);
    }

    // Clear a specific cookie
    private void clearCookie(HttpServletResponse response, String name) {
        ResponseCookie cookie = ResponseCookie
                .from(name, "")
                .httpOnly(true)
                .secure(true)
                .path(PATH)
                .sameSite(SAME_SITE)
                .maxAge(0)
                .build();

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                cookie.toString()
        );
    }

    // Clear authentication cookies
    public void clearAuthCookies(HttpServletResponse response) {
        clearCookie(response, ACCESS_TOKEN);
        clearCookie(response, REFRESH_TOKEN);
    }
}
