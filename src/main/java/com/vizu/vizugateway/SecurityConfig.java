package com.vizu.vizugateway;
import javax.crypto.spec.SecretKeySpec; import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Value; import org.springframework.context.annotation.*; import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer; import org.springframework.security.oauth2.jwt.*; import org.springframework.security.web.SecurityFilterChain;
@Configuration public class SecurityConfig {
 @Bean SecurityFilterChain securityFilterChain(HttpSecurity h)throws Exception{return h.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(a->a.requestMatchers("/api/v1/identidade/auth/**","/actuator/health").permitAll().anyRequest().authenticated()).oauth2ResourceServer(o->o.jwt(j->{})).build();}
 @Bean JwtDecoder jwtDecoder(@Value("${app.jwt.secret}")String s){return NimbusJwtDecoder.withSecretKey(new SecretKeySpec(s.getBytes(StandardCharsets.UTF_8),"HmacSHA256")).build();}
}
