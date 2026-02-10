package com.job.application.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDTO {
	  private Long id;

	    @NotBlank(message = "Company name must not be empty")
	    @Size(min = 3, max = 100, message = "Company name must be between 3 and 100 characters")
	    private String name;

	    @NotBlank(message = "Company description must not be empty")
	    @Size(min = 10, max = 1000, message = "Company description must be between 10 and 1000 characters")
	    private String description;

}
