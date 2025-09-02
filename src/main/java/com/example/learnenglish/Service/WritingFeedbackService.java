package com.example.learnenglish.Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Categories;
import com.example.learnenglish.Entity.Writing_Feedback;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.Repository.WritingFeedbackRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WritingFeedbackService {

    private final WritingFeedbackRepository feedbackRepository;

    public Response GetAllFeedback() {
        List<Writing_Feedback> feedbacks = feedbackRepository.findAll();
        if (feedbacks.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.CATEGORY_NOT_EXISTED))
                    .build();
        }
        return Response.builder()
                .status(true)
                .message(feedbacks)
                .build();
    }
    public Response GetDetailFeedbackById(int feedbackid) {
        Writing_Feedback feedback = feedbackRepository.findById(feedbackid)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        return Response.builder()
                .status(true)
                .message(feedback)
                .build();
    }
    public Response AddFeedback(Writing_Feedback addFeedbackRequest) {
        Writing_Feedback feedback = feedbackRepository.save(addFeedbackRequest);
        return Response.builder()
                .status(true)
                .message(feedback)
                .build();
    }
    public Response UpdateFeedback(int feedbackid, Writing_Feedback updateFeedbackRequest) {
        Writing_Feedback feedback = feedbackRepository.findById(feedbackid)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        if (feedbackid != feedback.getFeedbackId()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.CATEGORY_NOT_EXISTED))
                    .build();
        }
        feedbackRepository.save(feedback);
            return Response.builder()
                .status(true)
                .message(feedback)
                .build();
    }
    public Response DeleteFeedback(int feedbackid) {
        Writing_Feedback feedback = feedbackRepository.findById(feedbackid)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        feedbackRepository.delete(feedback);
        return Response.builder()
                .status(true)
                .message(feedback)
                .build();
    }
    public Response staticWriting(){
        List<Writing_Feedback> writings = feedbackRepository.findAll();
        long counttotalerror_grammar = writings.stream()
                                        .filter(wri -> wri.getGrammarErrors() != null && !wri.getGrammarErrors().isEmpty())
                                        .count();
        long counttotalerror_vocab = writings.stream()
                                        .filter(wri -> wri.getVocabulayryErrors() != null && !wri.getVocabulayryErrors().isEmpty())
                                        .count();
        double scoreavg = writings.stream()
                                .mapToInt(Writing_Feedback::getScore)
                                .average()
                                .orElse(0.0);
        
        return Response.builder()
                .status(true)
                .message(Map.of(
                    "total_writings", writings.size(),
                    "grammar_errors", counttotalerror_grammar,
                    "vocabulary_errors", counttotalerror_vocab,
                    "Score",scoreavg
                ))
                .build();
    }
}
