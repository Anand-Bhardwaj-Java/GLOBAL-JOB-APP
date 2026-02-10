package com.job.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.application.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long>{

}
