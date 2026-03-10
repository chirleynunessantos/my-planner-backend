package br.com.myplanner.infra;
import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class CorsConfig implements WebMvcConfigurer {

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration configuration = new CorsConfiguration();
	    
	    // SUA ORIGEM!
	    configuration.setAllowedOrigins(Arrays.asList("http://127.0.0.1:5501")); 
	    
	    // Métodos (OPTIONS é obrigatório se você usa POST/PUT/DELETE)
	    configuration.setAllowedMethods(Arrays.asList("GET", "POST", "OPTIONS","PUT","DELETE"));
	    
	    // Permite cabeçalhos personalizados (como Authorization)
	    configuration.setAllowedHeaders(Arrays.asList("*"));
	    // Se você estiver enviando cookies ou tokens de autenticação no futuro
	
	    configuration.setAllowCredentials(true); 
	    //Agora eu defino que as configuracoes que coloquei vai servir para todas as rotas do meu sistema
	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();	    

	    source.registerCorsConfiguration("/**", configuration); 
	    
	    return source;
	}
}