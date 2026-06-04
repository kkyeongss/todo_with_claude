package com.example.demo.controller;

import com.example.demo.dto.SessionUser;
import com.example.demo.dto.TodoCreateRequest;
import com.example.demo.dto.TodoResponse;
import com.example.demo.dto.TodoUpdateRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.TodoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static com.example.demo.controller.UserController.SESSION_USER_KEY;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;
    private final UserRepository userRepository;

    public TodoController(TodoService todoService, UserRepository userRepository) {
        this.todoService = todoService;
        this.userRepository = userRepository;
    }

    // 세션에서 User 조회 — 미로그인이면 401 예외
    private User requireLogin(HttpSession session) {
        SessionUser sessionUser = (SessionUser) session.getAttribute(SESSION_USER_KEY);
        if (sessionUser == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        return userRepository.findById(sessionUser.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다."));
    }

    // ── 전체 조회 ─────────────────────────────────────────
    @GetMapping
    public List<TodoResponse> list(HttpSession session) {
        User user = requireLogin(session);
        return todoService.getAll(user);
    }

    // ── 단건 조회 ─────────────────────────────────────────
    @GetMapping("/{id}")
    public TodoResponse getOne(@PathVariable Long id, HttpSession session) {
        User user = requireLogin(session);
        return todoService.getById(id, user);
    }

    // ── 등록 ──────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<TodoResponse> create(@RequestBody TodoCreateRequest request, HttpSession session) {
        User user = requireLogin(session);
        TodoResponse created = todoService.create(request, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ── 수정 ──────────────────────────────────────────────
    @PutMapping("/{id}")
    public TodoResponse update(@PathVariable Long id, @RequestBody TodoUpdateRequest request, HttpSession session) {
        User user = requireLogin(session);
        return todoService.update(id, request, user);
    }

    // ── 완료 토글 ─────────────────────────────────────────
    @PatchMapping("/{id}/toggle")
    public TodoResponse toggle(@PathVariable Long id, HttpSession session) {
        User user = requireLogin(session);
        TodoResponse todo = todoService.getById(id, user);
        return todoService.update(id, new TodoUpdateRequest(todo.getTitle(), todo.getDescription(), !todo.isDone()), user);
    }

    // ── 삭제 ──────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, HttpSession session) {
        User user = requireLogin(session);
        todoService.delete(id, user);
        return ResponseEntity.noContent().build();
    }
}
