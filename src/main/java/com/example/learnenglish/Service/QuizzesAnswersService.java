package com.example.learnenglish.Service;

import lombok.RequiredArgsConstructor;
import java.security.DrbgParameters.Reseed;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Quizz_Answers;
import com.example.learnenglish.Repository.QuizzAnswersRepository;
import com.example.learnenglish.Repository.QuizzesRepository;

@Service
@RequiredArgsConstructor
public class QuizzesAnswersService {
    
    private final QuizzAnswersRepository quizzAnswersRepository;

    public Response GetAllQuizzsAnswers() {
        List<Quizz_Answers> quizzeanswers = quizzAnswersRepository.findAll();
        if (quizzeanswers.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.QIZZS_NOT_EXISTED))
                    .build();
        }
        return Response.builder()
                .status(true)
                .message(quizzeanswers)
                .build();
    }
    public Response GetDetailQuizzAnswersById(int answerid) {
        Quizz_Answers quizz_answers = quizzAnswersRepository.findById(answerid)
                .orElseThrow(() -> new AppException(ErrorCode.QIZZS_ANSWERS_NOT_EXISTED));
        return Response.builder()
                .status(true)
                .message(quizz_answers)
                .build();
    }   
    public Response AddQuizzAnswers(Quizz_Answers addQuizzAnswersRequest) {
        Quizz_Answers quizz_answers = quizzAnswersRepository.save(addQuizzAnswersRequest);
        return Response.builder()
                .status(true)
                .message(quizz_answers)
                .build();
    }
    public Response UpdateQuizzAnswers(int answerid, Quizz_Answers updateQuizzAnswersRequest) {
        Quizz_Answers quizz_answers = quizzAnswersRepository.findById(answerid)
                .orElseThrow(() -> new AppException(ErrorCode.QIZZS_ANSWERS_NOT_EXISTED));
       
        quizzAnswersRepository.save(quizz_answers);
        return Response.builder()
                .status(true)
                .message(quizz_answers)
                .build();
    }
    public Response DeleteQuizzsAnswers(int id){
        Quizz_Answers quizz_Answers = quizzAnswersRepository.findById(id)
                                                        .orElseThrow(()->  new AppException(ErrorCode.QIZZS_NOT_EXISTED));
        quizzAnswersRepository.delete(quizz_Answers);
        return Response.builder()
                        .status(true)
                        .message(Map.of("Code",ErrorCode.DELETE_SUCCESS,"data",quizz_Answers))
                        .build();
    }

}
