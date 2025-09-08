package com.emmanuelanene.BukaExpress.review.services;

import com.emmanuelanene.BukaExpress.response.Response;
import com.emmanuelanene.BukaExpress.review.dtos.ReviewDTO;

import java.util.List;

public interface ReviewService {
    Response<ReviewDTO> createReview(ReviewDTO reviewDTO);
    Response<List<ReviewDTO>> getReviewsForMenu(Long menuId);
    Response<Double> getAverageRating(Long menuId);
}
