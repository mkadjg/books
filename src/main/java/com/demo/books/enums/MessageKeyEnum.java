package com.demo.books.enums;

public enum MessageKeyEnum {
    // user
    SUCCESS_REGISTER("success.register"),
    SUCCESS_MANAGE_PROFILE("success.manage.profile"),
    ERROR_USER_NOT_FOUND("error.user.not.found"),

    // auth
    SUCCESS_LOGIN("success.login"),
    ERROR_INVALID_CREDENTIAL("error.invalid.credential"),

    // books
    SUCCESS_RETRIEVE_BOOKS("success.retrieve.books"),
    SUCCESS_CREATE_BOOKS("success.create.books"),
    SUCCESS_UPDATE_BOOKS("success.update.books"),
    SUCCESS_DELETE_BOOKS("success.delete.books"),
    ERROR_BOOK_NOT_FOUND("error.book.not.found"),

    // transaction
    SUCCESS_PURCHASE("success.purchase"),
    SUCCESS_RETRIEVE_HISTORY("success.retrieve.history"),
    ERROR_INSUFFICIENT_STOCK("error.insufficient.stock")
    ;

    private final String key;

    MessageKeyEnum(String key) {
        this.key = key;
    }

    public String key() {
        return key;
    }
}
