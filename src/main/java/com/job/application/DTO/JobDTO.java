package com.job.application.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobDTO {
	 private Long id;

	    @NotBlank(message = "Job title must not be empty")
	    @Size(min = 3, max = 100, message = "Job title must be between 3 and 100 characters")
	    private String jobTitle;

	    @NotBlank(message = "Job description must not be empty")
	    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
	    private String description;

	    @NotNull(message = "Minimum salary is required")
	    @Positive(message = "Minimum salary must be greater than 0")
	    private Double minSalary;

	    @NotNull(message = "Maximum salary is required")
	    @Positive(message = "Maximum salary must be greater than 0")
	    private Double maxSalary;

	    @NotBlank(message = "Job location must not be empty")
	    @Size(min = 2, max = 100, message = "Location must be between 2 and 100 characters")
	    private String location;
}
