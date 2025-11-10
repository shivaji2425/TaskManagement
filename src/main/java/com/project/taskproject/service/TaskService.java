package com.project.taskproject.service;

import java.util.List;

import com.project.taskproject.payload.TaskDto;

public interface TaskService {

	 public TaskDto saveTasks(long userid , TaskDto taskDto);
	 
	 public List<TaskDto> getAllTasks(long userid);
	 
	 public TaskDto getTask(long userid, long taskId);
	 
	 public void deleteTask(long userid, long taskId);
	 
	
}
