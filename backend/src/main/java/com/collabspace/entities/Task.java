package com.collabspace.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "task")
@AttributeOverride(
	    name = "id",
	    column = @Column(name = "Task_id")
	)
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class Task extends BaseEntity{
	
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
	
	@ManyToOne
	@JoinColumn(name = "project_id")
	private Project project;
	
	@ManyToOne
	@JoinColumn(name="created_by")
	private ProjectMember createby;
	
	
	@ManyToOne
	@JoinColumn(name = "assigned_to")
	private ProjectMember assignedTo;
}
