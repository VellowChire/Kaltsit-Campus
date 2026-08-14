package com.tmall.campus.user;

import com.alibaba.wireless.security.SecExceptionCode;
import com.baidu.mobads.sdk.internal.C5718ay;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: UserTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\n\u0010\tJ1\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/user/UserTracker;", "", "", "eventId", "", "", "args", "", "reportLogin", "(I[Ljava/lang/String;)V", "reportUpdate", "", "isSuccess", "reportBind", "(IZ[Ljava/lang/String;)V", "reportLogout", "([Ljava/lang/String;)V", "reportDeactivate", "<init>", "()V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UserTracker {

    @NotNull
    public static final UserTracker INSTANCE = new UserTracker();

    public final void reportLogin(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("user", "login", eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportUpdate(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("user", C25842a.f78984d, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportBind(int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("user", "bind", eventId, isSuccess, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportLogout(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("user", C5718ay.f21134b, SecExceptionCode.SEC_ERROR_MALDETECT, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportDeactivate(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("user", "deactivate", 1400, true, (String[]) Arrays.copyOf(args, args.length));
    }
}
