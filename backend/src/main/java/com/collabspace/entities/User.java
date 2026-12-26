package com.collabspace.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@AttributeOverride(
	    name = "id",
	    column = @Column(name = "user_id")
	)
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class User extends BaseEntity{

@NonNull
@Column(name = "full_name", length = 100, nullable = false)
private String fullName;

@NonNull
@Column(length = 100, nullable = false)
private String email;

@NonNull
@Column(length = 100, nullable = false)
private String password;

@NonNull
@Enumerated(EnumType.STRING)
@Column(name = "User_role", nullable = false)
private UserRole role;
}
