package br.cefetrj.projetospringboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfigurationSource;

import br.cefetrj.projetospringboot.security.CustomJwtAuthConverter;
import br.cefetrj.projetospringboot.service.UsuarioService;

@Configuration
@EnableMethodSecurity                           
public class SecurityConfig {
 
  @Bean 
  public SecurityFilterChain securityFilterChain(HttpSecurity http,
      CorsConfigurationSource cors,
      UsuarioService usuarioService) throws Exception {
    http
      .cors(c -> c.configurationSource(cors))      
      .csrf(csrf -> csrf.disable())               
      .sessionManagement(s -> s.sessionCreationPolicy(
          SessionCreationPolicy.STATELESS))      
      .authorizeHttpRequests(auth -> auth          
          .requestMatchers("/auth/google/**").permitAll()
          .anyRequest().authenticated())
          .oauth2ResourceServer(oauth2 ->oauth2 
          //.authenticationEntryPoint(new CustomAuthEntryPoint())
          //.accessDeniedHandler(new CustomAccessDeniedHandler())
          .jwt(jwt -> jwt.jwtAuthenticationConverter(
              new CustomJwtAuthConverter(usuarioService))));
    return http.build();
  }
}
