//package com.learning.dev.spring.myfirstapp.security;
//
//public class DemoSecurityConfig {

	package com.learning.dev.spring.myfirstapp.security;

	import org.springframework.context.annotation.Bean;
	import org.springframework.context.annotation.Configuration;
	import org.springframework.http.HttpMethod;
	import org.springframework.security.config.Customizer;
	import org.springframework.security.config.annotation.web.builders.HttpSecurity;
	import org.springframework.security.core.userdetails.User;
	import org.springframework.security.core.userdetails.UserDetails;
	import org.springframework.security.provisioning.InMemoryUserDetailsManager;
	import org.springframework.security.web.SecurityFilterChain;

	@Configuration
	public class DemoSecurityConfig {
	  @Bean
	    public InMemoryUserDetailsManager userDetailsManager() {

//	        UserDetails john = User.builder()
//	                .username("john")
//	                .password("{noop}test123")
//	                .roles("EMPLOYEE")
//	                .build();
//
//	        UserDetails mary = User.builder()
//	                .username("mary")
//	                .password("{noop}test123")
//	                .roles("EMPLOYEE", "MANAGER")
//	                .build();
//
//	        UserDetails susan = User.builder()
//	                .username("susan")
//	                .password("{noop}test123")
//	                .roles("EMPLOYEE", "MANAGER", "ADMIN")
//	                .build();
		   UserDetails KomPheak = User.builder()
	                .username("KomPheak")
	                .password("{noop}test321")
	                .roles("NORMAL")
	                .build();

	        UserDetails Seyha = User.builder()
	                .username("Seyha")
	                .password("{noop}test321")
	                .roles("NORMAL", "ADMIN")
	                .build();

	        UserDetails Bopha = User.builder()
	                .username("Bopha")
	                .password("{noop}test321")
	                .roles("NORMAL")
	                .build();
	        UserDetails Kuma = User.builder()
	                .username("Kuma")
	                .password("{noop}test321")
	                .roles("NORMAL")
	                .build();

	        return new InMemoryUserDetailsManager(KomPheak, Seyha, Bopha, Kuma);
	    }

	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	        http.authorizeHttpRequests(configurer ->
	                configurer
//	                        .requestMatchers(HttpMethod.GET, "/api/product").hasRole("EMPLOYEE")
//	                        .requestMatchers(HttpMethod.GET, "/api/product/").hasRole("EMPLOYEE")
//	                        .requestMatchers(HttpMethod.POST, "/api/product").hasRole("MANAGER")
//	                        .requestMatchers(HttpMethod.PUT, "/api/product").hasRole("MANAGER")
//	                        .requestMatchers(HttpMethod.PATCH, "/api/product/**").hasRole("MANAGER")
//	                        .requestMatchers(HttpMethod.DELETE, "/api/product/").hasRole("ADMIN")
	                .requestMatchers(HttpMethod.GET, "/api/product").hasRole("NORMAL")
                    .requestMatchers(HttpMethod.GET, "/api/product/**").hasRole("NORMAL")
                    .requestMatchers(HttpMethod.POST, "/api/product").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/api/product").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PATCH, "/api/product/**").hasRole("ADMIN")
	        );

	        // use HTTP Basic authentication
	        http.httpBasic(Customizer.withDefaults());

	        // disable Cross Site Request Forgery (CSRF)
	        // in general, not required for stateless REST APIs that use POST, PUT, DELETE and/or PATCH
	        http.csrf(csrf -> csrf.disable());

	        return http.build();
	    }
	}

