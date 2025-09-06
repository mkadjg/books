package com.demo.books.service;

import com.demo.books.dto.request.ManageProfileRequestDto;
import com.demo.books.dto.request.RegisterUserRequestDto;
import com.demo.books.dto.response.UserProfileResponseDto;
import com.demo.books.entity.Users;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.UsersRepository;
import com.demo.books.utils.MessageUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {
    private final MessageUtil messageUtil;
    private final UsersRepository usersRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserProfileResponseDto register(RegisterUserRequestDto requestDto) {
        Users users = modelMapper.map(requestDto, Users.class);
        users.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        return modelMapper.map(usersRepository.save(users), UserProfileResponseDto.class);
    }

    @Override
    public UserProfileResponseDto manageProfile(Long id, ManageProfileRequestDto requestDto) {
        Optional<Users> users = usersRepository.findById(id);

        if (users.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, messageUtil.get(MessageKeyEnum.ERROR_USER_NOT_FOUND));
        }

        modelMapper.map(requestDto, users.get());
        return modelMapper.map(usersRepository.save(users.get()), UserProfileResponseDto.class);
    }

}
