
package com.collabspace.entities;

import java.time.LocalDateTime;
import java.util.*;

import org.hibernate.annotations.CreationTimestamp;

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
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "project_members",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"project_id", "user_id"})
    }
)
@AttributeOverride(
	    name = "id",
	    column = @Column(name = "project_member_id")
	)
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class ProjectMember extends BaseEntity{

 
    @NonNull
    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "project_role", nullable = false)
    private ProjectRole projectRole;

    
    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "membership_status", nullable = false)
    private ProjectMembershipStatus membershipStatus =  ProjectMembershipStatus.ACTIVE;
    
   
    @OneToMany(mappedBy = "createby")
    private List<Task> createdTasks = new ArrayList<>();
    
    
    @OneToMany(mappedBy = "assignedTo")
    private List<Task> assignedTask=new ArrayList<>();
    
    
    @OneToMany(mappedBy = "writesBy")
    private List<Comment> comments=new ArrayList<>();

}
