package com.collabspace.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@AttributeOverride(name="id" ,column=@Column(name="codeVersion_id"))
@Table(name = "code_version")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor

public class CodeVersion extends BaseEntity{

	
@NonNull
 @Column(nullable = false)
 private Integer verNo;

@NonNull
 @Lob
 @Column(nullable = false)
 private String codeContent;
	
	@ManyToOne
	@JoinColumn(name = "file_id",nullable = false)
	private CodeFile codeFile;
}
