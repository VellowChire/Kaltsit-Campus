package com.tmall.campus.receiveshare.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ErrorCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/api/ErrorCode;", "", "", "code", "", "useServerTip", "(Ljava/lang/String;)Z", "<init>", "()V", "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ErrorCode {

    @NotNull
    public static final ErrorCode INSTANCE = new ErrorCode();

    public final boolean useServerTip(@Nullable String code) {
        return Intrinsics.areEqual(code, "CAMPUS_AREA_CODE_NULL") || Intrinsics.areEqual(code, "SERVICE_NOT_OPEN") || Intrinsics.areEqual(code, "MULTIPLE_RELATIONSHIP") || Intrinsics.areEqual(code, "ISV_CAMPUS_ID_NOT_EXITS");
    }
}
