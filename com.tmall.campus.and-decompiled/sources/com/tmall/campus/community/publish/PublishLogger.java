package com.tmall.campus.community.publish;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PublishLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\f\u0010\u0007¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/community/publish/PublishLogger;", "", "", "", "args", "", "reportStart", "([Ljava/lang/String;)V", "", "eventId", "reportUpload", "(I[Ljava/lang/String;)V", "reportProcess", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PublishLogger {

    @NotNull
    public static final PublishLogger INSTANCE = new PublishLogger();

    public final void reportStart(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("publish", "start", 3500, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportUpload(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("publish", "upload", eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportProcess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("publish", "process", 3503, true, (String[]) Arrays.copyOf(args, args.length));
    }
}
