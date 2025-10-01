package com.example.blog.reply;

import com.example.blog._core.errors.exception.Exception403;
import com.example.blog._core.errors.exception.Exception404;
import com.example.blog.board.Board;
import com.example.blog.board.BoardJpaRepository;
import com.example.blog.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ReplyService {

    private final ReplyJpaRepository replyJpaRepository;
    private final BoardJpaRepository boardJpaRepository;

    @Transactional
    public void save(ReplyRequest.SaveDTO saveDTO, User sessionUser) {
        Board board = boardJpaRepository.findById(saveDTO.getBoardId()).orElseThrow(() -> new Exception404("존재하지 않는 게시글에는 댓글을 작성할 수 없습니다"));
        Reply reply = saveDTO.toEntity(sessionUser, board);
        replyJpaRepository.save(reply);
    }

    public void delete(Long replyId, User sessionUser) {
        Reply reply = replyJpaRepository.findById(replyId).orElseThrow(() -> new Exception404("삭제할 댓글이 없습니다"));
        if (!reply.isReplyOwner(sessionUser.getId())) {
            throw new Exception403("본인이 작성한 댓글만 삭제할 수 있습니다.");
        }
        replyJpaRepository.deleteById(replyId);
    }

}
