package com.job.application.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "jobs")
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "job_title", nullable = false, length = 100)
	private String jobTitle;

	@Column(nullable = false, length = 1000)
	private String description;

	@Column(name = "min_salary", nullable = false)
	private Double minSalary;

	@Column(name = "max_salary", nullable = false)
	private Double maxSalary;

	@Column(nullable = false, length = 100)
	private String location;
	
	@ManyToOne
	@JoinColumn(name = "company_id")
	private Company company;


}
