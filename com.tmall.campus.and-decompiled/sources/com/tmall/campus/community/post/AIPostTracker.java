package com.tmall.campus.community.post;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AIPostTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0004\b\n\u0010\t¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/post/AIPostTracker;", "", "", "reportSuccess", "()V", "", "", "args", "reportInterrupt", "([Ljava/lang/String;)V", "reportError", "<init>", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIPostTracker {

    @NotNull
    public static final AIPostTracker INSTANCE = new AIPostTracker();

    public final void reportSuccess() {
        Logger.INSTANCE.info("AIPost", "success", 2000, true, new String[0]);
    }

    public final void reportInterrupt(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.error("AIPost", "interrupt", 2001, false, new String[0]);
    }

    public final void reportError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.error("AIPost", "failed", 2002, false, (String[]) Arrays.copyOf(args, args.length));
    }
}
