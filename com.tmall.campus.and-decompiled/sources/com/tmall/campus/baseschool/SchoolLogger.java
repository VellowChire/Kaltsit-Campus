package com.tmall.campus.baseschool;

import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: SchoolLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\r\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\r\u0010\u0007J!\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u0007J!\u0010\u000f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0007J)\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/baseschool/SchoolLogger;", "", "", "", "args", "", "reportCreateError", "([Ljava/lang/String;)V", "", "eventId", "reportUpdateSuccess", "(I[Ljava/lang/String;)V", "reportUpdateFailed", "reportSyncError", "reportSyncSuccess", "reportExecuteError", "reportPermission", "<init>", "()V", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SchoolLogger {

    @NotNull
    public static final SchoolLogger INSTANCE = new SchoolLogger();

    public final void reportCreateError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("school", AtomString.ATOM_EXT_create, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportUpdateSuccess(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("school", C25842a.f78984d, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportUpdateFailed(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("school", C25842a.f78984d, eventId, false, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportSyncError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("school", "localSync", 1601, false, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportSyncSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("school", "localSync", 1600, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportExecuteError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.error("school", IMUSWeexWatchAdapter.RECORD_EXECUTE, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportPermission(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("school", "locatePermission", eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }
}
