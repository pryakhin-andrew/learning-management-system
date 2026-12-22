package kz.bitlab.lms.tempentities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@MappedSuperclass
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Setter(AccessLevel.NONE)
	private Long id;

	@CreatedDate
	@Column(name = "created_time", nullable = false, updatable = false)
	@Setter(AccessLevel.NONE)
	private LocalDateTime createdTime;

	@LastModifiedDate
	@Column(name = "updated_time", nullable = false)
	@Setter(AccessLevel.NONE)
	private LocalDateTime updatedTime;


	@Override
	public final boolean equals(Object o) {
		if (this == o) return true;
		if (o == null) return false;
		if (getClass() != o.getClass()) return false;
		BaseEntity that = (BaseEntity) o;
		return id != null && Objects.equals(id, that.id);
	}


	@Override
	public final int hashCode() {
		return getClass().hashCode();
	}
}