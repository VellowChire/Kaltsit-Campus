package com.taobao.themis.fallback;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ServerError.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ServerError {

    @Nullable
    public final String errorMsg;

    @NotNull
    public final ErrorType errorType;

    @Nullable
    public final String requiredElement;

    public ServerError(@NotNull ErrorType errorType, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.errorType = errorType;
        this.errorMsg = str;
        this.requiredElement = str2;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @NotNull
    public final ErrorType getErrorType() {
        return this.errorType;
    }

    @Nullable
    public final String getRequiredElement() {
        return this.requiredElement;
    }
}
