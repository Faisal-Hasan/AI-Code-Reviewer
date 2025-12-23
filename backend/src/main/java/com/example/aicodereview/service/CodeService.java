package com.example.aicodereview.service;

import com.example.aicodereview.model.CodeSubmission;
import com.example.aicodereview.repository.CodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CodeService {

    @Autowired
    private CodeRepository codeRepository;
    public CodeSubmission createSubmission(CodeSubmission submission) {

        CodeSubmission saved = codeRepository.save(submission);
        return saved;

    }
}
