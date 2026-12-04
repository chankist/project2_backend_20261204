package com.css.home.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.css.home.entity.Project;
import com.css.home.entity.SiteUser;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByAuthor(SiteUser author);
}
