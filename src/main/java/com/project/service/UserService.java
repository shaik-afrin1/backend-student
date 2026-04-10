package com.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

import com.project.entity.User;
import com.project.repository.UserRepository;
import com.project.security.JwtUtil;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtil jwtUtil;

    public User register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));

        if(user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("student");
        }

        return repo.save(user);
    }

    public User login(String email, String password) {
        User user = repo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

        if(!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return user;
    }

    public String generateToken(User user) {
        return jwtUtil.generateToken(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = repo.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        String role = user.getRole() == null ? "student" : user.getRole();
        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            List.of(new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
        );
    }
}
