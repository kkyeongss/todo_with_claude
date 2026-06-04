package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.SessionUser;
import com.example.demo.dto.SignupRequest;
import com.example.demo.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class UserController {

    public static final String SESSION_USER_KEY = "loginUser";

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ── 회원가입 ──────────────────────────────────────────
    @PostMapping("/signup")
    public ResponseEntity<Void> signup(@RequestBody SignupRequest request) {
        userService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // ── 로그인 ────────────────────────────────────────────
    @PostMapping("/login")
    public SessionUser login(@RequestBody LoginRequest request, HttpSession session) {
        SessionUser sessionUser = userService.login(request);
        session.setAttribute(SESSION_USER_KEY, sessionUser);
        return sessionUser;
    }

    // ── 로그아웃 ──────────────────────────────────────────
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.noContent().build();
    }

    // ── 현재 로그인 유저 조회 ─────────────────────────────
    @GetMapping("/me")
    public SessionUser me(HttpSession session) {
        SessionUser sessionUser = (SessionUser) session.getAttribute(SESSION_USER_KEY);
        if (sessionUser == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        return sessionUser;
    }
}
