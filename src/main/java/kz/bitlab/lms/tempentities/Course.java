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
		name = "courses",
		uniqueConstraints = {
				@UniqueConstraint(name = "uk_courses_name", columnNames = "name")
		},
		indexes = {
				@Index(name = "idx_courses_created_time", columnList = "created_time")
		}
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Course extends BaseEntity {

	@Column(name = "name", nullable = false, length = 255)
	private String name;

	@Column(name = "description", nullable = false, columnDefinition = "TEXT")
	private String description;

	@Setter(AccessLevel.NONE)
	@OneToMany(
			mappedBy = "course",
			fetch = FetchType.LAZY,
			cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE},
			orphanRemoval = true
	)
	private List<Chapter> chapters = new ArrayList<>();


	@Builder
	public Course(String name, String description) {
		this.name = name;
		this.description = description;
	}


	public void addChapter(Chapter chapter) {
		if (chapter == null) {
			return;
		}
		chapters.add(chapter);
		chapter.setCourse(this);
	}


	public void removeChapter(Chapter chapter) {
		if (chapter == null) {
			return;
		}
		chapters.remove(chapter);
		chapter.setCourse(null);
	}


	public List<Chapter> getChaptersSorted() {
		List<Chapter> sorted = new ArrayList<>(chapters);
		sorted.sort(Comparator.comparing(Chapter::getOrderIndex));
		return Collections.unmodifiableList(sorted);
	}


	public void updateDetails(String name, String description) {
		this.name = name;
		this.description = description;
	}
}