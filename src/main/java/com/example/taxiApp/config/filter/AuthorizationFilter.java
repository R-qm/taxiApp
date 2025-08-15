package com.example.taxiApp.config.filter;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthorizationFilter extends OncePerRequestFilter {

    @Value("${spring.security.secret}")
    private String secret = "secret";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println(secret);
        String requestedApi = request.getServletPath();

        // Пропускаем публичные эндпоинты
        if (requestedApi.equals("/api/auth/register") ||
                requestedApi.equals("/api/auth/login")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring("Bearer ".length());

        try {
            // Проверка конфигурации секрета
            if (secret == null || secret.isEmpty()) {
                throw new IllegalStateException("JWT secret is not configured (null or empty)");
            }

            Algorithm algorithm = Algorithm.HMAC256(secret);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT decodedJWT = verifier.verify(token);

            String username = decodedJWT.getSubject();

            // Извлекаем authorities
            List<SimpleGrantedAuthority> authorities = decodedJWT
                    .getClaim("authorities")
                    .asList(SimpleGrantedAuthority.class);

            // Проверяем тип токена
            String tokenType = decodedJWT.getClaim("type_of_token").asString();

            if ("refresh".equals(tokenType)) {
                // Refresh токен нельзя использовать для обычных запросов
                response.sendError(HttpStatus.FORBIDDEN.value(), "Refresh token cannot be used for authorization");
                return;
            }

            // Создаем объект аутентификации
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(username, null, authorities);

            // Устанавливаем аутентификацию в контекст
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);

            filterChain.doFilter(request, response);

        } catch (JWTVerificationException ex) {
            // Обработка ошибок верификации JWT
            response.sendError(HttpStatus.UNAUTHORIZED.value(), "Invalid JWT token");
        } catch (IllegalStateException ex) {
            // Ошибка конфигурации
            response.sendError(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());
        }
    }
}

