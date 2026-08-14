package com.tmall.campus.p1494im;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IMTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ1\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/im/IMTracker;", "", "", "eventId", "", "success", "", "", "args", "", "track", "(IZ[Ljava/lang/String;)V", "<init>", "()V", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class IMTracker {

    @NotNull
    public static final IMTracker INSTANCE = new IMTracker();

    public final void track(int eventId, boolean success, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("messager", "init", eventId, success, (String[]) Arrays.copyOf(args, args.length));
    }
}
