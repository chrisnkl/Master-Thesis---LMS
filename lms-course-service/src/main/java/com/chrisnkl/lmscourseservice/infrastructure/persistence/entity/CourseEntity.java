package com.chrisnkl.lmscourseservice.infrastructure.persistence.entity;

import com.chrisnkl.lmscourseservice.infrastructure.persistence.entity.base.TimestampedEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name =  "courses")
@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
public class CourseEntity extends TimestampedEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 8)
    private String code;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 2000)
    private String summary;

    @Column(nullable = false)
    private String ownedBy;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name =  "course_assistants",
            joinColumns = @JoinColumn(name =  "course_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"course_id", "assistant_id"})
    )
    private Set<String> assistants = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY)
    private Set<AssignmentEntity> assignments = new HashSet<>();


    @Version
    private Long version;

}
