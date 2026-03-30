package org.project.tempo.tempo.infrastructure.transaction.config.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ThrottleFilter extends OncePerRequestFilter {

    private static final int MAX_REQUESTS = 3;
    private static final Duration WINDOW = Duration.ofMinutes(1);

    private final Map<String, Bucket> clientBuckets = new ConcurrentHashMap<>();
    private final ObjectMapper mapper;

    public ThrottleFilter(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    private Bucket buildBucket() {
        Bandwidth bandwidth = Bandwidth.builder()
                .capacity(MAX_REQUESTS)
                .refillIntervally(MAX_REQUESTS, WINDOW)
                .build();
        return Bucket.builder().addLimit(bandwidth).build();
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req,
                                    HttpServletResponse res,
                                    FilterChain chain) throws ServletException, IOException {
        String ip = req.getRemoteAddr();
        Bucket bucket = clientBuckets.computeIfAbsent(ip, k -> buildBucket());
        if (bucket.tryConsume(1)) {
            chain.doFilter(req, res);
        } else {
            res.setStatus(429);
            res.setContentType(MediaType.APPLICATION_JSON_VALUE);
            res.getWriter().write(mapper.writeValueAsString(
                    new ApiResponse(429, "Límite de solicitudes excedido. Máximo 3 por minuto.")
            ));
        }
    }
}
