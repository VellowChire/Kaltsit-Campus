package com.tmall.campus.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DoubleClickExitUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/utils/DoubleClickExitUtils;", "", "", "message", "", "isBackPressTwice", "(Ljava/lang/String;)Z", "", "lastBackTime", "J", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DoubleClickExitUtils {

    @NotNull
    public static final DoubleClickExitUtils INSTANCE = new DoubleClickExitUtils();
    public static long lastBackTime;

    public final boolean isBackPressTwice(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (System.currentTimeMillis() - lastBackTime <= 2000) {
            return true;
        }
        ToastUtils.showToast$default(message, 0, 2, null);
        lastBackTime = System.currentTimeMillis();
        return false;
    }
}
