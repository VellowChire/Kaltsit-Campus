package com.mxchip.sdk.nordicmesh.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class ExtendedInvalidCipherTextException extends Exception {
    private final Throwable cause;
    private final String message;
    private final String tag;

    public ExtendedInvalidCipherTextException(@NonNull String str, @Nullable Throwable th, String str2) {
        this.message = str;
        this.cause = th;
        this.tag = str2;
    }

    public String getTag() {
        return this.tag;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
