package com.tmall.campus.community.post.track;

import com.alibaba.wireless.security.SecExceptionCode;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PostDetailTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007J!\u0010\n\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/community/post/track/PostDetailTracker;", "", "", "", "args", "", "reportSuccess", "([Ljava/lang/String;)V", "reportError", "reportHitCacheSuccess", "reportHitCacheFailed", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PostDetailTracker {

    @NotNull
    public static final PostDetailTracker INSTANCE = new PostDetailTracker();

    public final void reportSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("postPreload", "success", SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("postPreload", "failed", 2401, false, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportHitCacheSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("postPreload", "hitCacheSuccess", SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_NO_APPKEY, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportHitCacheFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("postPreload", "hitCacheFailed", SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_INIT_FAILED, true, (String[]) Arrays.copyOf(args, args.length));
    }
}
