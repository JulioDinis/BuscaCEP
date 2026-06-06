package br.com.desafio_nava.BuscaCEP.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class RequestLogFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        long inicio = System.currentTimeMillis();

        log.info("Iniciando {} {}",
                request.getMethod(),
                request.getRequestURI());

        filterChain.doFilter(request, response);

        long tempo = System.currentTimeMillis() - inicio;

        log.info("Finalizando {} {} - Status: {} - {}ms",
                request.getMethod(),
                request.getRequestURI(),
                response.getStatus(),
                tempo);
    }
}