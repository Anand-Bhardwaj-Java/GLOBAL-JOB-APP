package com.job.application.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.job.application.DTO.ReviewDTO;
import com.job.application.entity.Company;
import com.job.application.entity.Review;
import com.job.application.exceptionhandle.ResourceNotFoundException;
import com.job.application.repository.CompanyRepository;
import com.job.application.repository.ReviewRepository;
import com.job.application.service.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CompanyRepository companyRepository;
    private final ModelMapper modelMapper;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
                             CompanyRepository companyRepository,
                             ModelMapper modelMapper) {
        this.reviewRepository = reviewRepository;
        this.companyRepository = companyRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ReviewDTO> getAllReviews() {
        return reviewRepository.findAll()
                .stream()
                .map(review -> {
                    ReviewDTO dto = modelMapper.map(review, ReviewDTO.class);
                    dto.setCompanyId(review.getCompany().getId());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public ReviewDTO getReviewById(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review not found with id : " + id));

        ReviewDTO dto = modelMapper.map(review, ReviewDTO.class);
        dto.setCompanyId(review.getCompany().getId());
        return dto;
    }

    @Override
    public ReviewDTO createReview(ReviewDTO reviewDTO) {
        Company company = companyRepository.findById(reviewDTO.getCompanyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id : " + reviewDTO.getCompanyId()));

        Review review = modelMapper.map(reviewDTO, Review.class);
        review.setCompany(company);

        Review savedReview = reviewRepository.save(review);
        ReviewDTO dto = modelMapper.map(savedReview, ReviewDTO.class);
        dto.setCompanyId(company.getId());

        return dto;
    }

    @Override
    public ReviewDTO updateReview(Long id, ReviewDTO reviewDTO) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review not found with id : " + id));

        review.setTitle(reviewDTO.getTitle());
        review.setDescription(reviewDTO.getDescription());
        review.setRating(reviewDTO.getRating());

        Review updatedReview = reviewRepository.save(review);
        ReviewDTO dto = modelMapper.map(updatedReview, ReviewDTO.class);
        dto.setCompanyId(updatedReview.getCompany().getId());

        return dto;
    }

    @Override
    public void deleteReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review not found with id : " + id));

        reviewRepository.delete(review);
    }
}
