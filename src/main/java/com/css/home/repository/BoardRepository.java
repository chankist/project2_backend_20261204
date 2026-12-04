package com.css.home.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.css.home.entity.Board;
import com.css.home.entity.SiteUser;

public interface BoardRepository extends JpaRepository<Board, Long> {

	List<Board> findByAuthor(SiteUser author);
}
