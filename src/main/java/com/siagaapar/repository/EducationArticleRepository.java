package com.siagaapar.repository;

import com.siagaapar.model.EducationArticle;
import java.util.List;

public interface EducationArticleRepository extends BaseRepository<EducationArticle, Long> {
    List<EducationArticle> findByCategory(EducationArticle.Category category);
    List<EducationArticle> findAllByOrderByCreatedAtDesc();
}
