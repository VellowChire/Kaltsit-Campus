package com.alibaba.ability.utils;

import com.alibaba.ability.InterfaceInjection;
import com.alibaba.ability.inject.ILogging;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LoggingUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\t"}, m86443d2 = {"Lcom/alibaba/ability/utils/LoggingUtils;", "", "()V", "logE", "", "tag", "", "msg", "logI", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class LoggingUtils {

    @NotNull
    public static final LoggingUtils INSTANCE = new LoggingUtils();

    public final void logE(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILogging logging = InterfaceInjection.INSTANCE.getLogging();
        if (logging != null) {
            logging.tLogE("Megability/Internal", tag, msg);
        }
    }

    public final void logI(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILogging logging = InterfaceInjection.INSTANCE.getLogging();
        if (logging != null) {
            logging.tLogI("Megability/Internal", tag, msg);
        }
    }
}
