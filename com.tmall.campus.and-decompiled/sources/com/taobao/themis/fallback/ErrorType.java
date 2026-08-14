package com.taobao.themis.fallback;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ErrorType.kt */
/* JADX INFO: loaded from: classes6.dex */
public enum ErrorType {
    STATUS_CODE("statusCode"),
    DOCUMENT_SIZE_TOO_SMALL("documentSizeTooSmall"),
    REQUIRED_ELEMENTS_NOT_FOUND("requiredElementsNotFound");


    @NotNull
    private final String description;

    ErrorType(String str) {
        this.description = str;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.description;
    }
}
