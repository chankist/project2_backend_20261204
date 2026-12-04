package com.css.home.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.css.home.entity.Board;
import com.css.home.entity.SiteUser;
import com.css.home.repository.BoardRepository;
import com.css.home.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {

	public final BoardRepository boardRepository;
	public final UserRepository userRepository;
	
	// 1. 내 할 일 목록만 조회
    public List<Board> getMyBoards(String username) {
        SiteUser user = getUser(username);
        return boardRepository.findByAuthor(user);
    }

    // 2. 할 일 등록 (작성자 자동 연결)
    public Board createBoard(Board board, String username) {
        SiteUser user = getUser(username);
        board.setAuthor(user);
        if (board.getCreateAt() == null) {
            board.setCreateAt(LocalDateTime.now());
        }
        return boardRepository.save(board);
    }

    // 3. 할 일 수정 (본인 확인 필수)
    @Transactional
    public Board updateBoard(Long id, Board updated, String username) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "할 일을 찾을 수 없습니다."));

        // 작성자 본인 검증!
        if (!board.getAuthor().getUsername().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "본인의 할 일만 수정할 수 있습니다.");
        }

        board.setCategory(updated.getCategory());
        board.setTitle(updated.getTitle());
        board.setContent(updated.getContent());
        return board;
    }

    // 4. 할 일 삭제 (본인 확인 필수)
    public void deleteBoard(Long id, String username) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "할 일을 찾을 수 없습니다."));

        // 작성자 본인 검증!
        if (!board.getAuthor().getUsername().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "본인의 할 일만 삭제할 수 있습니다.");
        }

        boardRepository.delete(board);
    }

    private SiteUser getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다."));
    }

}
