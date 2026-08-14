package com.tmall.campus.launcher;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StorageTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006\"\u00020\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/launcher/StorageTracker;", "", "", "point", "", "eventId", "", "args", "", "report", "(Ljava/lang/String;I[Ljava/lang/String;)V", "<init>", "()V", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class StorageTracker {

    @NotNull
    public static final StorageTracker INSTANCE = new StorageTracker();

    public final void report(@NotNull String point, int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("Storage", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }
}
