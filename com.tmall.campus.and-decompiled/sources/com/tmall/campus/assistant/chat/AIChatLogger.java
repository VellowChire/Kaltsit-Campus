package com.tmall.campus.assistant.chat;

import com.anythink.core.common.p115b.C4541e;
import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AIChatLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/AIChatLogger;", "", "", "message", "", "d", "(Ljava/lang/String;)V", C4541e.f11120a, "<init>", "()V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIChatLogger {

    @NotNull
    public static final AIChatLogger INSTANCE = new AIChatLogger();

    /* JADX INFO: renamed from: d */
    public final void m78651d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logger.d$default(Logger.INSTANCE, "AIChat", message, null, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m78652e(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logger.e$default(Logger.INSTANCE, "AIChat", message, null, 4, null);
    }
}
