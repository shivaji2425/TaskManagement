package com.project.taskproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.taskproject.payload.TaskDto;
import com.project.taskproject.service.TaskService;

@RestController
@RequestMapping("/api")
public class TaskController {
	@Autowired
	private TaskService taskService;
	// save the task
	@PostMapping("{userId}/tasks")
	public ResponseEntity<TaskDto> saveTask(@PathVariable(name = "userId") long id ,@RequestBody TaskDto taskDto){
		return new ResponseEntity<TaskDto>(taskService.saveTasks(id, taskDto), HttpStatus.CREATED);
	}
	// get all task for the userid
	@GetMapping("{userId}/tasks")
	public ResponseEntity<List<TaskDto>> getAllTasks(@PathVariable(name = "userId") long userid){
		
		return new ResponseEntity<List<TaskDto>>(taskService.getAllTasks(userid), HttpStatus.OK);
	}
	@GetMapping("{userId}/tasks/{taskId}")
	public ResponseEntity<TaskDto> getTask(@PathVariable(value ="userId") long userid,@PathVariable(value ="taskId") long taskId){
		
		return new ResponseEntity<TaskDto>(taskService.getTask(userid, taskId),HttpStatus.OK);
	}
	@DeleteMapping("{userId}/tasks/{taskId}")
	public ResponseEntity<String> deleteTask(@PathVariable(value ="userId") long userid,@PathVariable("taskId") long taskId) {
		taskService.deleteTask(userid, taskId);
		
		return new ResponseEntity<String>("Task deleted successfully!!", HttpStatus.OK);
	}
	// get indiv task
	// delete  indiv task

}
