package com.collabspace.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "Code_File")
@AttributeOverride(name="id" ,column=@Column(name="codeFile_id"))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class CodeFile  extends BaseEntity{

	@NonNull
	@Column(length = 100, nullable = false)
	private String fileName;
	@NonNull
	private String filePath;

	private String language;
	
	@ManyToOne
	@JoinColumn(name="project_id")
	private Project project;
	
	@OneToMany(mappedBy = "codeFile",
	           cascade = CascadeType.ALL,
	           orphanRemoval = true)
	private List<CodeVersion> versions = new ArrayList<>();
}
