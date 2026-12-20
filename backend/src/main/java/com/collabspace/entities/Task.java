package com.collabspace.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "task")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class Task {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "task_id")
	private Long taskId;
	
	@NonNull
	@Column(name = "task_title", length = 100, nullable = false)
	private String title;

	@NonNull
	@Column(name = "task_desc", length = 300, nullable = false)
	private String taskDesc;
	
	@NonNull
	@Column(name="task_priority")
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	@NonNull
	@Column(name="task_status")
	@Enumerated(EnumType.STRING)
	private Status status;
	
	@NonNull
	@Column(name="task_Due_Date")
	private LocalDate dueDate;
	
	
	@NonNull
	@Column(name="filess_path",length = 1000)
	private String filePath;

	@OneToMany(mappedBy = "task")
	private List<Comment> comments;
	
}
