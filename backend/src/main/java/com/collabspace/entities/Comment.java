package com.collabspace.entities;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "comment")
@AttributeOverride(
	    name = "id",
	    column = @Column(name = "Comment_id")
	)
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class Comment extends BaseEntity {
	
	@NonNull
	@Column(name = "comment_text", length = 300, nullable = false)
	private String commentText;
	
	@ManyToOne
	@JoinColumn(name = "task_id")
	private Task task;

	@ManyToOne
	@JoinColumn(name="writes_by")
	private ProjectMember writesBy;
}
