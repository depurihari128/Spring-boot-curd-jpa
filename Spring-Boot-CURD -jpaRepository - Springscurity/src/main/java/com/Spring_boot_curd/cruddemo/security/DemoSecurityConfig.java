package com.Spring_boot_curd.cruddemo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class DemoSecurityConfig {
    // add support for Jdbc .... no Hordcode
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource){
        /*JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);
        //define query to    retrieve a user  by username
        //how to create the users ,regular dql
        jdbcUserDetailsManager.setUsersByUsernameQuery("select  userid ,Pw,active from members where user_id");
        //how to find the roles
        //define query to retrieve  the authorities /role by username
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(" select user_id, role from roles where user_id=?"
        );

         */

        return new JdbcUserDetailsManager(dataSource);
    }

    // restrict Access based  on roles

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(configurer -> configurer
                .requestMatchers(HttpMethod.GET, "/api/employees").hasRole("EMPLOYEE")
                .requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE")
                .requestMatchers(HttpMethod.POST, "/api/employees").hasRole("MANAGER")
                .requestMatchers(HttpMethod.PUT, "/api/employees").hasRole("MANAGER")
                .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN")
        );

        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());
        return http.build();
    }
    /*@Bean
    public InMemoryUserDetailsManager userDetailsManager(){
        UserDetails john = User.builder()
                .username("john")
                .password("{noop}test123")
                .roles("EMPLOYEE")  // must match .hasRole("EMPLOYEE")
                .build();

        UserDetails mary = User.builder()
                .username("mary")
                .password("{noop}test123")

                .roles("EMPLOYEE", "MANAGER")  // must match .hasRole("MANAGER")
                .build();
        UserDetails susan = User.builder()
                .username("susan")
                .password("{noop}test123")

                .roles("EMPLOYEE", "MANAGER","ADMIN")  // must match .hasRole("MANAGER")
                .build();

        return new InMemoryUserDetailsManager(john,mary,susan);
    }

     */
}
