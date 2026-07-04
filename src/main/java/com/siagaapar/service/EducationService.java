package com.siagaapar.service;

import com.siagaapar.model.EducationArticle;
import com.siagaapar.repository.EducationArticleRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EducationService {

    private final EducationArticleRepository educationArticleRepository;

    public EducationService(EducationArticleRepository educationArticleRepository) {
        this.educationArticleRepository = educationArticleRepository;
    }

    public List<EducationArticle> getArticles(String category) {
        if (category != null && !category.isEmpty()) {
            EducationArticle.Category cat = EducationArticle.Category.valueOf(category.toUpperCase());
            return educationArticleRepository.findByCategory(cat);
        }
        List<EducationArticle> list = new ArrayList<>();
        for (EducationArticle a : educationArticleRepository.findAllByOrderByCreatedAtDesc()) {
            list.add(a);
        }
        return list;
    }
}
