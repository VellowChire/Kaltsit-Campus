package com.tmall.campus.photoselector;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SelectorTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/photoselector/SelectorTracker;", "", "", "", "args", "", "reportOriginResult", "([Ljava/lang/String;)V", "reportTransformedResult", "reportMissingSuffix", "<init>", "()V", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SelectorTracker {

    @NotNull
    public static final SelectorTracker INSTANCE = new SelectorTracker();

    public final void reportOriginResult(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.info("photo_selector", "origin_result", (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportTransformedResult(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.info("photo_selector", "transformed_result", (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportMissingSuffix(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("photo_selector", "missing_suffix", (String[]) Arrays.copyOf(args, args.length));
    }
}
