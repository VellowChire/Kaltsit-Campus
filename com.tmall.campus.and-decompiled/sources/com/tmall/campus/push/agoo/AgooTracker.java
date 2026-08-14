package com.tmall.campus.push.agoo;

import com.amap.api.services.core.AMapException;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AgooTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007J!\u0010\n\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007J!\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/push/agoo/AgooTracker;", "", "", "", "args", "", "reportInit", "([Ljava/lang/String;)V", "reportMessage", "reportClick", "reportDismiss", "reportError", "<init>", "()V", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AgooTracker {

    @NotNull
    public static final AgooTracker INSTANCE = new AgooTracker();

    public final void reportInit(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(AtomString.ATOM_EXT_push, "init", 1800, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportMessage(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(AtomString.ATOM_EXT_push, "message", AMapException.CODE_AMAP_CLIENT_ERROR_PROTOCOL, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportClick(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(AtomString.ATOM_EXT_push, "click", AMapException.CODE_AMAP_CLIENT_SOCKET_TIMEOUT_EXCEPTION, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportDismiss(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(AtomString.ATOM_EXT_push, "dismiss", AMapException.CODE_AMAP_CLIENT_URL_EXCEPTION, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(AtomString.ATOM_EXT_push, "error", AMapException.CODE_AMAP_CLIENT_UNKNOWHOST_EXCEPTION, false, (String[]) Arrays.copyOf(args, args.length));
    }
}
