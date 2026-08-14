package com.tmall.campus.route;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RouteTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/route/RouteTracker;", "", "", "", "args", "", "report", "([Ljava/lang/String;)V", "reportError", "reportInvalidUrl", "<init>", "()V", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class RouteTracker {

    @NotNull
    public static final RouteTracker INSTANCE = new RouteTracker();

    public final void report(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.info("router", "intercept", (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("router", "error", (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportInvalidUrl(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("router", "invalidRouter", (String[]) Arrays.copyOf(args, args.length));
    }
}
