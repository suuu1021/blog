package com.example.blog.board;

import com.example.blog._core.errors.exception.Exception403;
import com.example.blog._core.errors.exception.Exception404;
import com.example.blog.reply.Reply;
import com.example.blog.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class BoardService {

    private final BoardJpaRepository boardJpaRepository;

    @Transactional
    public Board save(BoardRequest.SaveDTO saveDTO, User sessionUser) {
        Board board = saveDTO.toEntity(sessionUser);
        boardJpaRepository.save(board);
        return board;
    }


    public Page<Board> findAll(Pageable pageable) {
        Page<Board> boardPage = boardJpaRepository.findAllJoinUser(pageable);
        return boardPage;
    }


    public Board findById(Long id) {
        Board board = boardJpaRepository.findByIdJoinUser(id).orElseThrow(() -> {
            return new Exception404("게시글을 찾을 수 없습니다");
        });
        return board;
    }


    @Transactional
    public Board updateById(Long id, BoardRequest.UpdateDTO updateDTO,
                            User sessionUser) {
        Board board = boardJpaRepository.findById(id).orElseThrow(() -> {
            return new Exception404("해당 게시글이 존재하지 않습니다");
        });
        if (!board.isBoardOwner(sessionUser.getId())) {
            throw new Exception403("본인이 작성한 게시글만 수정 가능");
        }
        board.update(updateDTO);
        return board;
    }

    @Transactional
    public void deleteById(Long id, User sessionUser) {
        Board board = boardJpaRepository.findById(id).orElseThrow(() -> {
            return new Exception404("삭제하려는 게시글이 없습니다");
        });
        if (!board.isBoardOwner(sessionUser.getId())) {
            throw new Exception403("본인이 작성한 게시글만 삭제할 수 있습니다");
        }
        boardJpaRepository.deleteById(id);
    }


    public void checkBoardOwner(Long boardId, Long userId) {
        Board board = findById(boardId);
        if (!board.isBoardOwner(userId)) {
            throw new Exception403("본인 게시글만 수정할 수 있습니다.");
        }
    }

    public Board findByIdWithReplies(Long id, User sessionUser) {
        Board board = boardJpaRepository.findByIdJoinUser(id).orElseThrow(() -> new Exception404("게시글을 찾을 수 없습니다"));
        if (sessionUser != null) {
            boolean isBoardOwner = board.isBoardOwner(sessionUser.getId());
            board.setBoardOwner(isBoardOwner);
        }

        List<Reply> replies = board.getReplies();

        if (sessionUser != null) {
            replies.forEach(reply -> {
                boolean isReplyOwner = reply.isReplyOwner(sessionUser.getId());
                reply.setReplyOwner(isReplyOwner);
            });
        }
        return board;
    }
}
