package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.CandidateCreateDTO;
import com.example.demo.entity.Candidate;
import com.example.demo.repository.CandidateRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private CandidateRepository candidateRepository;

    public CandidateController(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Candidate>> createCandidate(@Valid @RequestBody CandidateCreateDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setFullName(dto.getFullName());
        candidate.setEmail(dto.getEmail());
        candidate.setAge(dto.getAge());
        candidate.setYearsOfExperience(dto.getYearsOfExperience());

        Candidate savedCandidate = candidateRepository.save(candidate);

        // Chuẩn hóa cấu trúc trả về ngay cả khi thành công
        ApiResponse<Candidate> response = ApiResponse.<Candidate>builder()
                .status("SUCCESS")
                .message("Đăng ký tài khoản ứng viên thành công!")
                .data(savedCandidate)
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}