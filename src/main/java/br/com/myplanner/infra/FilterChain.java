package br.com.myplanner.infra;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class FilterChain {

	@Autowired 
	Autenticacao  autenticacao;
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
		return httpSecurity
				.cors(Customizer.withDefaults())
				.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth
						.requestMatchers(HttpMethod.POST, "/usuarios").permitAll()
						.requestMatchers(HttpMethod.GET, "/usuarios").permitAll()
						.requestMatchers(HttpMethod.PUT, "/usuarios").authenticated()
						.requestMatchers(HttpMethod.DELETE, "/usuarios").authenticated()	
						
						.requestMatchers(HttpMethod.POST, "/login").permitAll()
						
						.requestMatchers(HttpMethod.POST,"/tarefas").authenticated()
						.requestMatchers(HttpMethod.GET,"/tarefas").authenticated()
						.requestMatchers(HttpMethod.PUT,"/tarefas").authenticated()
						.requestMatchers(HttpMethod.DELETE,"/tarefas").authenticated()
						
						.requestMatchers(HttpMethod.POST,"/metas").authenticated()
						.requestMatchers(HttpMethod.GET,"/metas").authenticated()
						.requestMatchers(HttpMethod.PUT,"/metas").authenticated()
						.requestMatchers(HttpMethod.DELETE,"/metas").authenticated()
						.anyRequest().authenticated()
						
						
						)
				.addFilterBefore(autenticacao, UsernamePasswordAuthenticationFilter.class)
				.build();
	}
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) {
		return configuration.getAuthenticationManager();
	}
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
