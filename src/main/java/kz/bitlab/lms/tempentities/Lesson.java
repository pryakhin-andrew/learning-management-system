package kz.bitlab.lms.tempentities;

import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@Entity
@Table(
		name = "lessons",
		uniqueConstraints = {
				@UniqueConstraint(name = "uk_lessons_chapter_order", columnNames = {"chapter_id", "order_index"}),
				@UniqueConstraint(name = "uk_lessons_chapter_name", columnNames = {"chapter_id", "name"})
		},
		indexes = {
				@Index(name = "idx_lessons_chapter_id", columnList = "chapter_id"),
				@Index(name = "idx_lessons_chapter_order", columnList = "chapter_id, order_index")
		}
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Lesson extends BaseEntity {

	@Column(name = "name", nullable = false, length = 255)
	private String name;

	@Column(name = "description", nullable = false, columnDefinition = "TEXT")
	private String description;

	@Lob
	@Column(name = "content", nullable = false, columnDefinition = "TEXT")
	private String content;

	@Column(name = "order_index", nullable = false, check = @CheckConstraint(constraint = "order_index > 0"))
	private Integer orderIndex;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(
			name = "chapter_id",
			nullable = false,
			updatable = false
	)
	private Chapter chapter;


	@Builder
	public Lesson(String name, String description, String content, Integer orderIndex) {
		this.name = name;
		this.description = description;
		this.content = content;
		this.orderIndex = orderIndex;
	}


	public void updateDetails(String name, String description, String content, Integer orderIndex) {
		this.name = name;
		this.description = description;
		this.content = content;
		this.orderIndex = orderIndex;
	}
}