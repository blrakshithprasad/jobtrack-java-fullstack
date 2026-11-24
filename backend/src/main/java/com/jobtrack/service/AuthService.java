package com.jobtrack.service;
import com.jobtrack.dto.AuthDtos.*;import com.jobtrack.entity.User;import com.jobtrack.repository.UserRepository;import com.jobtrack.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.stereotype.Service;
@Service public class AuthService {
 private final UserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthService(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public AuthResponse register(RegisterRequest r){String email=r.email().trim().toLowerCase();if(users.existsByEmail(email))throw new IllegalArgumentException("An account with this email already exists");User u=new User();u.setFullName(r.fullName().trim());u.setEmail(email);u.setPassword(encoder.encode(r.password()));users.save(u);return new AuthResponse(jwt.generate(email),u.getFullName(),email);}
 public AuthResponse login(LoginRequest r){String email=r.email().trim().toLowerCase();User u=users.findByEmail(email).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));if(!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");return new AuthResponse(jwt.generate(email),u.getFullName(),email);}
}
