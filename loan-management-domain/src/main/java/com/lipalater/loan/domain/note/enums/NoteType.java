package com.lipalater.loan.domain.note.enums;

import java.util.HashMap;
import java.util.Map;
import lombok.Getter;

@Getter
public enum NoteType {

    CLIENT(100, "noteType.client", "clients"), //
    LOAN(200, "noteType.loan", "loans"), //
    LOAN_TRANSACTION(300, "noteType.loan.transaction", "loanTransactions"), //
    SAVING_ACCOUNT(500, "noteType.saving", "savings"), //
    GROUP(600, "noteType.group", "groups"), //
    SHARE_ACCOUNT(700, "noteType.shares", "accounts/share"), //
    SAVINGS_TRANSACTION(800, "noteType.savings.transaction", "savingsTransactions");

    private final Integer value;
    private final String code;
    private final String apiUrl;

    NoteType(final Integer value, final String code, final String apiUrl) {
        this.value = value;
        this.code = code;
        this.apiUrl = apiUrl;
    }

    public static NoteType fromInt(final int i) {
        return switch (i) {
            case 100 -> CLIENT;
            case 200 -> LOAN;
            case 300 -> LOAN_TRANSACTION;
            case 500 -> SAVING_ACCOUNT;
            case 600 -> GROUP;
            case 700 -> SHARE_ACCOUNT;
            case 800 -> SAVINGS_TRANSACTION;
            default -> throw new IllegalArgumentException("No note type " + i);
        };
    }

    @Override
    public String toString() {
        return name().toString();
    }

    private static final Map<String, NoteType> apiUrlToEnumMap = new HashMap<>();

    static {
        for (final NoteType type : NoteType.values()) {
            apiUrlToEnumMap.put(type.apiUrl, type);
        }
    }

    public static NoteType fromApiUrl(final String url) {
        final NoteType type = apiUrlToEnumMap.get(url);
        return type;
    }

}
