package com.gabriel.Todo_api.controller;

import com.gabriel.Todo_api.entity.Task;
import com.gabriel.Todo_api.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")

public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping
    public List<Task> listarTodos(){
        return taskRepository.findAll();
    }

    @PostMapping
    public Task criar(@RequestBody Task task){
        return taskRepository.save(task);
    }

    @DeleteMapping("/{id}")
    public void removerTask(@PathVariable Long id){
        taskRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Task atualizarTask(@PathVariable Long id){
        Task task = taskRepository.findById(id).orElseThrow(); // busca e guarda o valor numa variável, se não encontrar lança uma exceção

        task.setDone(!task.isDone()); // Inverter o done

        return taskRepository.save(task); // Salvar e retornar
    }
}
