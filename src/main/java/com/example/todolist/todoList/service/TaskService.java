package com.example.todolist.todoList.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todolist.todoList.model.Task;
import com.example.todolist.todoList.repository.TaskRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

//    find all task
    public List<Task> getAllTask(){
        return taskRepository.findAll();
    }
//  find task by id
    public Optional<Task>getTaskById(Long id){
        return taskRepository.findById(id);
    }

//    Create Task
    public Task createTask(Task task){
        return taskRepository.save(task);
    }
//    update task
    public Task updateTask(Long id,Task updatedTask) throws Exception {
        Optional<Task> existingTask=taskRepository.findById(id);
        if(existingTask.isPresent()){
            Task task =existingTask.get();
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            return taskRepository.save(task);
        }else{
            throw new Exception("Task not found");
        }
    }

//    delete task
    public void deleteTask(Long id){
         taskRepository.deleteById(id);
    }


}
