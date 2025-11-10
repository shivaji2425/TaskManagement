package com.project.taskproject.entity;



import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data       // it is user to generate the getters and setters 
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users", uniqueConstraints = {
		@UniqueConstraint(columnNames = {"email"})
}
)  //  @table to give the table name  in the DB, 
public class Users {

	
   @Id     // it refers the primary key 
   @GeneratedValue(strategy = GenerationType.IDENTITY) // it will in auto increment the value
	private long id;
	
   @Column(name = "name", nullable = false )
	private String name;
   
   @Column(name = "email", nullable = false)
	private String email;
   
   @Column(name = "password", nullable = false)
	private String password;
   
   
}
