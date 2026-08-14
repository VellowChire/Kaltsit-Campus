package com.tmall.campus.messager.photosolve;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PhotoSolveTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\"\u00020\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveTracker;", "", "", "tag", "", "args", "", "reportInfo", "(Ljava/lang/String;[Ljava/lang/String;)V", "reportError", "<init>", "()V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PhotoSolveTracker {

    @NotNull
    public static final PhotoSolveTracker INSTANCE = new PhotoSolveTracker();

    public final void reportInfo(@NotNull String tag, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.info("photo_solve", tag, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportError(@NotNull String tag, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.error("photo_solve", tag, (String[]) Arrays.copyOf(args, args.length));
    }
}
