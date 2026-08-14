package com.tmall.campus.members;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PayChannelTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/members/PayChannelTracker;", "", "", "", "args", "", "report", "([Ljava/lang/String;)V", "<init>", "()V", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PayChannelTracker {

    @NotNull
    public static final PayChannelTracker INSTANCE = new PayChannelTracker();

    public final void report(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("payChannel", "pay", (String[]) Arrays.copyOf(args, args.length));
    }
}
