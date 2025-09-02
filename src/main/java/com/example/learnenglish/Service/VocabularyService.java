package com.example.learnenglish.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.learnenglish.Entity.Vocabulary;
import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.Repository.VocabularyRepositopory;

@Service
@RequiredArgsConstructor
public class VocabularyService {
    
    private final VocabularyRepositopory vocabularyRepositopory;

    public Response GetAllVocabulary() {
        List<Vocabulary> vocabularies = vocabularyRepositopory.findAll();
        if (vocabularies.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.VOCABULARY_NOT_EXISTED))
                    .build();
        }
        return Response.builder()
                .status(true)
                .message(vocabularies)
                .build();
    }
    public Response GetDetailVocabularyById(int vocabid) {
        Vocabulary vocabulary = vocabularyRepositopory.findById(vocabid)
                .orElseThrow(() -> new AppException(ErrorCode.VOCABULARY_NOT_EXISTED));
        return Response.builder()
                .status(true)
                .message(vocabulary)
                .build();
    }
    public Response AddVocabulary(Vocabulary addVocabularyRequest) {
        Optional<Vocabulary> vocabularyexist = vocabularyRepositopory.findByWord(addVocabularyRequest.getWord());
        if (vocabularyexist.isPresent()) {
            return Response.builder()
                    .status(false)
                    .message("Vocabulary word already exists")
                    .build();
        }
        Vocabulary vocabulary = vocabularyRepositopory.save(addVocabularyRequest);
        return Response.builder()
                .status(true)
                .message(vocabulary)
                .build();
    }
    public Response UpdateVocabulary(int vocabid, Vocabulary updateVocabularyRequest) {
        Vocabulary vocabulary = vocabularyRepositopory.findById(vocabid)
                .orElseThrow(() -> new AppException(ErrorCode.VOCABULARY_NOT_EXISTED));
        if (vocabid != vocabulary.getVocabId()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.VOCABULARY_NOT_EXISTED))
                    .build();
        }
        vocabularyRepositopory.save(vocabulary);
        return Response.builder()
                .status(true)
                .message(vocabulary)
                .build();
    }
    public Response DeleteVocabulary(int vocabid) {
        Vocabulary vocabulary = vocabularyRepositopory.findById(vocabid)
                .orElseThrow(() -> new AppException(ErrorCode.VOCABULARY_NOT_EXISTED));
        vocabularyRepositopory.delete(vocabulary);
        return Response.builder()
                .status(true)
                .message(vocabulary)
                .build();
    }
    public Response GetVocabularyByTopicId(int id){
        List<Vocabulary> vocabularies = vocabularyRepositopory.findByTopic_TopicId(id);
        if (vocabularies.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.VOCABULARY_NOT_EXISTED))
                    .build();
        }
        return Response.builder()
                        .status(true)
                        .message(vocabularies)
                        .build();
    }
    public Response LearnedVocabulary(int id){
        Vocabulary vocabulary = vocabularyRepositopory.findById(id)
                                                        .orElseThrow(()-> new AppException(ErrorCode.VOCABULARY_NOT_EXISTED));
        vocabulary.setIsLearn(true);
        vocabularyRepositopory.save(vocabulary);
        return Response.builder()
                .status(true)
                .message(vocabulary)
                .build();
    }
    public Response randomVocabulary() {
        List<Vocabulary> vocabularies = vocabularyRepositopory.findAll();
        if (vocabularies.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.VOCABULARY_NOT_EXISTED))
                    .build();
        }
        

        List<Vocabulary> unlearnedVocabularies = vocabularies.stream()
                .filter(vocab -> !vocab.getIsLearn())
                .toList();
  
        if (unlearnedVocabularies.isEmpty()) {
            vocabularies.forEach(vocab -> {
                vocab.setIsLearn(false);
                vocabularyRepositopory.save(vocab);
            });
            unlearnedVocabularies = vocabularies;
        }
        
        int randomIndex = (int) (Math.random() * unlearnedVocabularies.size());
        Vocabulary randomVocabulary = unlearnedVocabularies.get(randomIndex);
        
        return Response.builder()
                .status(true)
                .message(randomVocabulary)
                .build();
    }
    public Response staticVocabulary(){
        List<Vocabulary> allVocabularies = vocabularyRepositopory.findAll();
        if(allVocabularies.isEmpty())
        {
                return Response.builder()
                                .status(false)
                                .message("không có từ vựng trong db")
                                .build();
        }       
        long totalCount = allVocabularies.size();
        long learnedCount = allVocabularies.stream()
                .filter(vocab -> vocab.getIsLearn())
                .count();
        long unlearnedCount = totalCount - learnedCount;
        float process = (learnedCount/totalCount)*100;
        return Response.builder()
                .status(true)
                .message(Map.of(
                    "total", totalCount,
                    "learned", learnedCount,
                    "unlearned", unlearnedCount,
                    "process",process
                ))
                .build();
    }


}
