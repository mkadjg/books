package com.demo.books.service;

import com.demo.books.dto.request.LoginRequestDto;
import com.demo.books.entity.Users;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.UsersRepository;
import com.demo.books.utils.MessageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final MessageUtil messageUtil;
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String login(LoginRequestDto requestDto) {
        Optional<Users> users = usersRepository.findByUsername(requestDto.getUsername());

        if (users.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, messageUtil.get(MessageKeyEnum.ERROR_INVALID_CREDENTIAL));
        }

        if (!passwordEncoder.matches(requestDto.getPassword(), users.get().getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, messageUtil.get(MessageKeyEnum.ERROR_INVALID_CREDENTIAL));
        }

        return "this is token";
    }

}
