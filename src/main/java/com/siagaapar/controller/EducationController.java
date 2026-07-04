package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.model.EducationArticle;
import com.siagaapar.service.EducationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/education")
public class EducationController {

    private final EducationService educationService;

    public EducationController(EducationService educationService) {
        this.educationService = educationService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EducationArticle>>> getArticles(
            @RequestParam(required = false) String category) {
        List<EducationArticle> articles = educationService.getArticles(category);
        return ResponseEntity.ok(ApiResponse.success(articles));
    }
}
