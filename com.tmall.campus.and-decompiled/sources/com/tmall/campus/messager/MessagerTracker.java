package com.tmall.campus.messager;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MessagerTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/messager/MessagerTracker;", "", "", "eventId", "", "success", "", "", "args", "", "trackLogin", "(IZ[Ljava/lang/String;)V", "trackMessage", "(Z[Ljava/lang/String;)V", "<init>", "()V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MessagerTracker {

    @NotNull
    public static final MessagerTracker INSTANCE = new MessagerTracker();

    public final void trackLogin(int eventId, boolean success, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("messager", "login", eventId, success, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void trackMessage(boolean success, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("messager", "message", 0, success, (String[]) Arrays.copyOf(args, args.length));
    }
}
