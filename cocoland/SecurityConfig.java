  package com.example.cocoland.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.http.HttpMethod;
// import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// import org.springframework.security.core.userdetails.User;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.provisioning.InMemoryUserDetailsManager;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// @EnableWebSecurity
// @EnableMethodSecurity
// public class SecurityConfig {

//     @Bean
//     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//         http
//             .csrf(csrf -> csrf.disable())

//             .authorizeHttpRequests(auth -> auth

//                 // 🌐 Public pages (LOGIN + SIGNUP ADDED)
//                 .requestMatchers(
//                         "/login.html",
//                         "/signup.html",
//                         "/www.html",
//                         "/about.html",
//                         "/products.html",
//                         "/order.html",
//                         "/contacts.html",
//                         "/css/**",
//                         "/image/**"
//                 ).permitAll()

//                 // API access
//                 .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
//                 .requestMatchers("/api/orders/**").permitAll()
//                 .requestMatchers("/api/contacts/**").permitAll()

//                 // Admin only
//                 .requestMatchers("/admin/**").hasRole("ADMIN")

//                 .anyRequest().authenticated()
//             )

//             // 🔐 LOGIN CONFIG
//             .formLogin(form -> form
//                 .loginPage("/login.html")
//                 .loginProcessingUrl("/login")
//                 .defaultSuccessUrl("/admin.html", true)
//                 .failureUrl("/login.html?error=true")
//                 .permitAll()
//             )

//             // 🚪 LOGOUT
//             .logout(logout -> logout
//                 .logoutUrl("/logout")
//                 .logoutSuccessUrl("/login.html")
//                 .permitAll()
//             );

//         return http.build();
//     }

//     // 👤 TEMP USERS (LOGIN + ADMIN)
//     @Bean
//     public UserDetailsService userDetailsService() {

//         UserDetails admin = User
//                 .withUsername("admin")
//                 .password("{noop}admin123")
//                 .roles("ADMIN")
//                 .build();

//         UserDetails user = User
//                 .withUsername("user")
//                 .password("{noop}user123")
//                 .roles("USER")
//                 .build();

//         return new InMemoryUserDetailsManager(admin, user);
//     }
// }
















// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.http.HttpMethod;
// import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// @EnableMethodSecurity
// public class SecurityConfig {

//     @Bean
//     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//         http
//             .csrf(csrf -> csrf.disable())

//             .authorizeHttpRequests(auth -> auth

//                 // ✅ PUBLIC PAGES
//                 .requestMatchers(
//                         "/login.html",
//                         "/register.html",
//                         "/signup.html",
//                         "/www.html",
//                         "/about.html",
//                         "/products.html",
//                         "/order.html",
//                         "/contacts.html",
//                         "/css/**",
//                         "/image/**"
//                 ).permitAll()

//                 // ✅ AUTH APIs
//                 .requestMatchers("/api/auth/**").permitAll()

//                 // OTHER APIs
//                 .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
//                 .requestMatchers("/api/orders/**").permitAll()
//                 .requestMatchers("/api/contacts/**").permitAll()

//                 .anyRequest().authenticated()
//             );

//         return http.build();
//     }
// }




// @Configuration
// @EnableMethodSecurity
// public class SecurityConfig {

//      @Bean
//      public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//         http
//             .csrf(csrf -> csrf.disable())
//              .authorizeHttpRequests(auth -> auth

//                  // ✅ allow ALL pages
//                  .requestMatchers(
//                         "/**"
//                  ).permitAll()
//              );

//          return http.build();
//      }
//  }




@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // ✅ disable csrf
            .csrf(csrf -> csrf.disable())

            // ✅ allow everything
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            )

            // ✅ VERY IMPORTANT (disable default login)
            .formLogin(form -> form.disable())

            // ✅ disable http basic also
            .httpBasic(httpBasic -> httpBasic.disable());

        return http.build();
    }
}







