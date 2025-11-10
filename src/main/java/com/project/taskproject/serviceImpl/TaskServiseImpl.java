package com.project.taskproject.serviceImpl;

import java.util.List;import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.taskproject.entity.Task;
import com.project.taskproject.entity.Users;
import com.project.taskproject.exception.APIException;
import com.project.taskproject.exception.TaskNotFound;
import com.project.taskproject.exception.UserNotFound;
import com.project.taskproject.payload.TaskDto;
import com.project.taskproject.repository.TaskRepository;
import com.project.taskproject.repository.UserRepository;
import com.project.taskproject.service.TaskService;

@Service
public class TaskServiseImpl implements TaskService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private TaskRepository taskRepository;
	@Autowired
	private ModelMapper modelMapper;
	@Override
	public TaskDto saveTasks(long userid, TaskDto taskDto) {
		// TODO Auto-generated method stub
		Users user = userRepository.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("User ID %d not found", userid))
				);
		Task task =modelMapper.map(taskDto , Task.class);
		// we have to set the user data to the task for we have given the foreign key
		task.setUser(user);
		// After setting the user to task save the data in DB
		Task savedTask = taskRepository.save(task);
		return modelMapper.map(savedTask, TaskDto.class);
	}

	@Override
	public List<TaskDto> getAllTasks(long userid) {
		
		userRepository.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("User ID %d not found", userid))
				); 
		List<Task> tasks = taskRepository.findAllByUsersId(userid);
			
		return tasks.stream().map(
				task -> modelMapper.map(task, TaskDto.class)).collect(Collectors.toList());
	}

	@Override
	public TaskDto getTask(long userid, long taskId) {
		
		Users users = userRepository.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("User ID %d not found", userid))
				);
		Task task = taskRepository.findById(taskId).orElseThrow(
				() -> new TaskNotFound(String.format("Task ID %d not found", taskId))
				);
		if(users.getId() != task.getUsers().getId()) {
			throw new APIException(String.format("Task ID %d is not belongs to User ID %d", taskId,userid));
		}
		return modelMapper.map(task, TaskDto.class);
	}

	@Override
	public void deleteTask(long userid, long taskId) {
		// TODO Auto-generated method stub
		Users users = userRepository.findById(userid).orElseThrow(
				() -> new UserNotFound(String.format("User ID %d not found", userid))
				);
		Task task = taskRepository.findById(taskId).orElseThrow(
				() -> new TaskNotFound(String.format("Task ID %d not found", taskId))
				);
		if(users.getId() != task.getUsers().getId()) {
			throw new APIException(String.format("Task ID %d is not belongs to User ID %d", taskId,userid));
		}
	          taskRepository.deleteById(taskId);
	}

}
