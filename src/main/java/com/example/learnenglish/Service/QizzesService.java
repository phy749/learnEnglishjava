package com.example.learnenglish.Service;

import lombok.RequiredArgsConstructor;
import java.security.DrbgParameters.Reseed;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Quizzes;
import com.example.learnenglish.Repository.QuizzesRepository;

@Service
@RequiredArgsConstructor
public class QizzesService {
    
    private final QuizzesRepository quizzesRepository;

    public Response GetAllQuizzs() {
        List<Quizzes> quizzes = quizzesRepository.findAll();
        if (quizzes.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(ErrorCode.QIZZS_NOT_EXISTED)
                    .build();
        }
        return Response.builder()
                .status(true)
                .message(quizzes)
                .build();
    }
    public Response GetDetailQuizzById(int quizid) {
        Quizzes quizzes = quizzesRepository.findById(quizid)
                .orElseThrow(() -> new AppException(ErrorCode.QIZZS_NOT_EXISTED));
        return Response.builder()
                .status(true)
                .message(quizzes)
                .build();
    }
    public Response AddQuizz(Quizzes addQuizzRequest) {
        Quizzes quizzes = quizzesRepository.save(addQuizzRequest);
        return Response.builder()
                .status(true)
                .message(quizzes)
                .build();
    }
    public Response UpdateQuizz(int quizid, Quizzes updateQuizzRequest) {
        Quizzes quizzes = quizzesRepository.findById(quizid)
                .orElseThrow(() -> new AppException(ErrorCode.QIZZS_NOT_EXISTED));
        if (quizid != quizzes.getQuizId()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.QIZZS_NOT_EXISTED))
                    .build();
        }
        quizzesRepository.save(quizzes);
        return Response.builder()
                .status(true)
                .message(quizzes)
                .build();
    }
    public Response DeleteQuizz(int quizid) {
        Quizzes quizzes = quizzesRepository.findById(quizid)
                .orElseThrow(() -> new AppException(ErrorCode.QIZZS_NOT_EXISTED));
        quizzesRepository.delete(quizzes);
        return Response.builder()
                .status(true)
                .message(quizzes)
                .build();
    }


}
