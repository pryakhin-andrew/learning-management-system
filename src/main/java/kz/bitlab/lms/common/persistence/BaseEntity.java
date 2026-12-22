package kz.bitlab.lms.common.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Version
	@Column(nullable = false)
	private Long version = 0L;

	@CreatedDate
	@Column(name = "created_time", nullable = false, updatable = false)
	private LocalDateTime createdTime;

	@LastModifiedDate
	@Column(name = "updated_time", nullable = false)
	private LocalDateTime updatedTime;
}
