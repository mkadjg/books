package com.demo.books.utils;

import com.demo.books.enums.MessageKeyEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
@RequiredArgsConstructor
public class MessageUtil {
    private final MessageSource messageSource;

    public String get(MessageKeyEnum messageKey, Object... args) {
        Locale locale = LocaleContextHolder.getLocale();
        Object[] safeArgs = (args == null || args.length == 0) ? new Object[]{""} : args;
        return messageSource.getMessage(messageKey.key(), safeArgs, locale);
    }
}

