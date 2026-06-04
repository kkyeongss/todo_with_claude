package com.example.demo.service;

import com.example.demo.dto.TodoCreateRequest;
import com.example.demo.dto.TodoResponse;
import com.example.demo.dto.TodoUpdateRequest;
import com.example.demo.entity.Todo;
import com.example.demo.entity.User;
import com.example.demo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Transactional
    public TodoResponse create(TodoCreateRequest request, User user) {
        Todo todo = new Todo(request.getTitle(), request.getDescription(), user);
        return TodoResponse.from(todoRepository.save(todo));
    }

    public List<TodoResponse> getAll(User user) {
        return todoRepository.findAllByUser(user).stream()
                .map(TodoResponse::from)
                .collect(Collectors.toList());
    }

    public TodoResponse getById(Long id, User user) {
        Todo todo = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new NoSuchElementException("해당 투두를 찾을 수 없습니다."));
        return TodoResponse.from(todo);
    }

    @Transactional
    public TodoResponse update(Long id, TodoUpdateRequest request, User user) {
        Todo todo = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new NoSuchElementException("해당 투두를 찾을 수 없습니다."));
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setDone(request.isDone());
        return TodoResponse.from(todo);
    }

    @Transactional
    public void delete(Long id, User user) {
        Todo todo = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new NoSuchElementException("해당 투두를 찾을 수 없습니다."));
        todoRepository.delete(todo);
    }
}
