package com.tmall.campus.apicenter;

import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: APICenterLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/apicenter/APICenterLogger;", "", "", "message", "", "error", "(Ljava/lang/String;)V", "<init>", "()V", "campus_apicenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class APICenterLogger {

    @NotNull
    public static final APICenterLogger INSTANCE = new APICenterLogger();

    @JvmStatic
    public static final void error(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logger.error("APICenter", "parseResponse", message);
    }
}
