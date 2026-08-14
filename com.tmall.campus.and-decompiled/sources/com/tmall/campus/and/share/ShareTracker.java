package com.tmall.campus.and.share;

import com.ali.user.mobile.rpc.ApiConstants;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ShareTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0004\"\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareTracker;", "", "", "point", "", "args", "", ApiConstants.ApiField.INFO, "(Ljava/lang/String;[Ljava/lang/String;)V", "<init>", "()V", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ShareTracker {

    @NotNull
    public static final ShareTracker INSTANCE = new ShareTracker();

    public final void info(@NotNull String point, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.info("share", point, (String[]) Arrays.copyOf(args, args.length));
    }
}
