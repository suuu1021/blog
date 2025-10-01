package com.example.blog.user;

import com.example.blog._core.errors.exception.Exception400;
import com.example.blog._core.errors.exception.Exception404;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserJpaRepository userJpaRepository;

    @Transactional
    public User join(UserRequest.JoinDTO joinDTO) {
        userJpaRepository.findByUsername(joinDTO.getUsername())
                .ifPresent(user1 -> {
                    throw new Exception400("이미 존재하는 사용자명입니다");
                });
        return userJpaRepository.save(joinDTO.toEntity());
    }

    public User login(UserRequest.LoginDTO loginDTO) {
        return userJpaRepository
                .findByUsernameAndPassword(loginDTO.getUsername(), loginDTO.getPassword())
                .orElseThrow(() -> {
                    return new Exception400("사용자명 또는 비밀번호가 틀렸어요");
                });
    }

    public User findById(Long id) {
        return userJpaRepository.findById(id).orElseThrow(() -> {
            return new Exception404("사용자를 찾을 수 없습니다");
        });
    }

    @Transactional
    public User updateById(Long userId, UserRequest.UpdateDTO updateDTO) {
        User user = findById(userId);
        user.update(updateDTO);
        return user;
    }
}
