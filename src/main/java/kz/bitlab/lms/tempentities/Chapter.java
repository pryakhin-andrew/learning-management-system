package kz.bitlab.lms.tempentities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Getter
@Setter
@Entity
@Table(
		name = "chapters",
		uniqueConstraints = {
				@UniqueConstraint(name = "uk_chapters_course_order", columnNames = {"course_id", "order_index"}),
				@UniqueConstraint(name = "uk_chapters_course_name", columnNames = {"course_id", "name"})
		},
		indexes = {
				@Index(name = "idx_chapters_course_id", columnList = "course_id"),
				@Index(name = "idx_chapters_course_order", columnList = "course_id, order_index")
		}
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Chapter extends BaseEntity {

	@Column(name = "name", nullable = false, length = 255)
	private String name;

	@Column(name = "description", nullable = false, columnDefinition = "TEXT")
	private String description;

	@Column(name = "order_index", nullable = false, check = @CheckConstraint(constraint = "order_index > 0"))
	private Integer orderIndex;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(
			name = "course_id",
			nullable = false,
			updatable = false
	)
	private Course course;

	@Setter(AccessLevel.NONE)
	@OneToMany(
			mappedBy = "chapter",
			fetch = FetchType.LAZY,
			cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE},
			orphanRemoval = true
	)
	private List<Lesson> lessons = new ArrayList<>();


	@Builder
	public Chapter(String name, String description, Integer orderIndex) {
		this.name = name;
		this.description = description;
		this.orderIndex = orderIndex;
	}


	public void addLesson(Lesson lesson) {
		if (lesson == null) {
			return;
		}
		lessons.add(lesson);
		lesson.setChapter(this);
	}


	public void removeLesson(Lesson lesson) {
		if (lesson == null) {
			return;
		}
		lessons.remove(lesson);
		lesson.setChapter(null);
	}


	public List<Lesson> getLessonsSorted() {
		List<Lesson> sorted = new ArrayList<>(lessons);
		sorted.sort(Comparator.comparing(Lesson::getOrderIndex));
		return Collections.unmodifiableList(sorted);
	}


	public void updateDetails(String name, String description, Integer orderIndex) {
		this.name = name;
		this.description = description;
		this.orderIndex = orderIndex;
	}
}