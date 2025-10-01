package com.example.blog.reply;

import com.example.blog._core.utils.Define;
import com.example.blog.user.User;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequiredArgsConstructor
@Controller
public class ReplyController {

    private final ReplyService replyService;

    @PostMapping("/reply/save")
    public String save(ReplyRequest.SaveDTO saveDTO, HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        replyService.save(saveDTO, sessionUser);
        return "redirect:/board/" + saveDTO.getBoardId();
    }

    @DeleteMapping("/reply/{id}/delete")
    public String delete(@PathVariable(name = "id") Long replyId,
                         @RequestParam(name = "boardId") Long boardId,
                         HttpSession session) {
        User sessionUser = (User) session.getAttribute(Define.SESSION_USER);
        replyService.delete(replyId, sessionUser);
        return "redirect:/board/" + boardId;
    }
}
