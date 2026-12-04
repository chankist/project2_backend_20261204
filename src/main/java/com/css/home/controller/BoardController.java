package com.css.home.controller;

import java.security.Principal;
import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.css.home.entity.Board;
import com.css.home.service.BoardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping
    public List<Board> boardList(Principal principal) {
        return boardService.getMyBoards(principal.getName());
    }

    @PostMapping
    public Board boardCreate(@RequestBody Board board, Principal principal) {
        return boardService.createBoard(board, principal.getName());
    }

    @PutMapping("/{id}")
    public Board updateBoard(@PathVariable Long id, @RequestBody Board board, Principal principal) {
        return boardService.updateBoard(id, board, principal.getName());
    }

    @DeleteMapping("/{id}")
    public void deleteBoard(@PathVariable Long id, Principal principal) {
        boardService.deleteBoard(id, principal.getName());
    }
}
