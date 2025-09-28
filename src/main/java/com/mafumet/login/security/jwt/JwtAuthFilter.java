package com.mafumet.login.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro JWT que:
 * - Lee Authorization: Bearer <token>
 * - Valida el token con JwtService
 * - Carga el usuario con UserDetailsService
 * - Pone el Authentication en el SecurityContext
 * <p>
 * Importante: depende de UserDetailsService (no del UserService concreto)
 * para evitar ciclos con SecurityConfig.
 */
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthFilter(JwtService jwtService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        String path = request.getRequestURI();
        //System.out.println("🔎 JwtAuthFilter interceptando: " + path);

        String header = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (!StringUtils.hasText(header) || !header.startsWith("Bearer ")) {
            //System.out.println("⚠️ No se encontró header Authorization válido en: " + path);
            chain.doFilter(request, response);
            return;
        }

        String token = header.substring(7);
        //System.out.println("📦 Token recibido: " + token);

        try {
            if (jwtService.isValid(token)) {
                String email = jwtService.getSubject(token);
                //System.out.println("✅ Token válido. Usuario extraído: " + email);

                var userDetails = userDetailsService.loadUserByUsername(email);
                var authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities()
                );
                SecurityContextHolder.getContext().setAuthentication(authentication);

                //System.out.println("🔐 Autenticación establecida en SecurityContext para: " + email);
            } else {
                //System.out.println("❌ Token inválido en la request a: " + path);
            }
        } catch (Exception e) {
            //System.out.println("🔥 Error al procesar el token: " + e.getMessage());
        }

        chain.doFilter(request, response);
    }


    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return path.equals("/auth/login") || path.equals("/auth/register");
    }
}
