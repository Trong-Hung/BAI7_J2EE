package com.example.BAI_22.config;

import com.example.BAI_22.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private AccountService accountService;

    // Bộ mã hóa mật khẩu Bcrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    // Cấu hình phân quyền đường dẫn
    // Cấu hình phân quyền các đường dẫn (URL)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                        // Cho phép cả USER và ADMIN xem danh sách sản phẩm
                        .requestMatchers("/products").hasAnyRole("USER", "ADMIN")
                        // Yêu cầu quyền ADMIN cho các thao tác Thêm, Sửa, Xóa
                        .requestMatchers("/products/create", "/products/edit/**", "/products/delete/**").hasRole("ADMIN")
                        // Các yêu cầu khác đều phải đăng nhập
                        .anyRequest().authenticated()
                )
                // SỬA LẠI ĐOẠN NÀY: Chuyển hướng thẳng đến /products sau khi đăng nhập thành công
                .formLogin(form -> form
                        .defaultSuccessUrl("/products", true)
                        .permitAll()
                )
                // Cấu hình đăng xuất
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}