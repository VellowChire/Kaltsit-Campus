package com.tmall.campus.doorlock;

import com.taobao.accs.common.Constants;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: VocLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\n\"\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\n\"\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/doorlock/VocLogger;", "", "", "key", Constants.KYE_MAC_ADDRESS, "snNumber", "", "reportKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "subPoint", "", "args", "report", "(Ljava/lang/String;[Ljava/lang/String;)V", "reportTime", "([Ljava/lang/String;)V", "<init>", "()V", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class VocLogger {

    @NotNull
    public static final VocLogger INSTANCE = new VocLogger();

    public final void reportKey(@NotNull String key, @NotNull String macAddress, @NotNull String snNumber) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(snNumber, "snNumber");
        Logger.INSTANCE.debug("vocLock", "key", key, macAddress, snNumber);
    }

    public final void report(@NotNull String subPoint, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(subPoint, "subPoint");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger logger = Logger.INSTANCE;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(subPoint);
        spreadBuilder.addSpread(args);
        logger.debug("vocLock", subPoint, (String[]) spreadBuilder.toArray(new String[spreadBuilder.size()]));
    }

    public final void reportTime(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.debug("vocLock", "time", (String[]) Arrays.copyOf(args, args.length));
    }
}
