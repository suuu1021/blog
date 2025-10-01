package com.example.blog.board;

import com.example.blog._core.common.PageLink;
import com.example.blog._core.utils.Define;
import com.example.blog.user.User;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Controller
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/board/{id}/update-form")
    public String updateForm(@PathVariable(name = "id") Long boardId,
                             Model model,
                             HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        if (sessionUser == null) {
            return "redirect:/login-form";
        }
        boardService.checkBoardOwner(boardId, sessionUser.getId());
        Board board = boardService.findById(boardId);

        model.addAttribute("board", board);
        model.addAttribute(Define.SESSION_USER, sessionUser);

        return "board/update-form";
    }

    @PostMapping("/board/{id}/update")
    public String update(@PathVariable(name = "id") Long boardId,
                         BoardRequest.UpdateDTO reqDTO,
                         HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        if (sessionUser == null) {
            return "redirect:/login-form";
        }
        boardService.updateById(boardId, reqDTO, sessionUser);
        return "redirect:/board/" + boardId;
    }

    @PostMapping("/board/{id}/delete")
    public String delete(@PathVariable(name = "id") Long id, HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        if (sessionUser == null) {
            return "redirect:/login-form";
        }
        boardService.deleteById(id, sessionUser);
        return "redirect:/";
    }

    @GetMapping("/board/save-form")
    public String saveForm(HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        if (sessionUser == null) {
            return "redirect:/login-form";
        }
        return "board/save-form";
    }

    @PostMapping("/board/save")
    public String save(BoardRequest.SaveDTO reqDTO, HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        if (sessionUser == null) {
            return "redirect:/login-form";
        }
        boardService.save(reqDTO, sessionUser);
        return "redirect:/";
    }

    @GetMapping("/")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "1") int page,
                        @RequestParam(name = "size", defaultValue = "3") int size,
                        HttpSession session) {

        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("id").descending());
        Page<Board> boardPage = boardService.findAll(pageable);

        List<PageLink> pageLinks = new ArrayList<>();
        for (int i = 0; i < boardPage.getTotalPages(); i++) {
            pageLinks.add(new PageLink(i, i + 1, i == boardPage.getNumber()));
        }

        Integer previousPageNumber = boardPage.hasPrevious() ? boardPage.getNumber() : null;
        Integer nextPageNumber = boardPage.hasNext() ? boardPage.getNumber() + 2 : null;

        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);

        model.addAttribute("boardPage", boardPage);
        model.addAttribute("pageLinks", pageLinks);
        model.addAttribute("previousPageNumber", previousPageNumber);
        model.addAttribute("nextPageNumber", nextPageNumber);
        model.addAttribute(Define.SESSION_USER, sessionUser);

        return "index";
    }

    @GetMapping("/board/{id}")
    public String detail(@PathVariable(name = "id") Long id, Model model, HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        Board board = boardService.findByIdWithReplies(id, sessionUser);

        if (sessionUser != null) {
            board.setBoardOwner(board.isBoardOwner(sessionUser.getId()));
        }

        model.addAttribute("board", board);
        model.addAttribute(Define.SESSION_USER, sessionUser);
        return "board/detail";
    }
}