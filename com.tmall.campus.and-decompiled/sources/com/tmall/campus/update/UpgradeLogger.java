package com.tmall.campus.update;

import com.taobao.android.sopatch.common.Constants;
import com.taobao.login4android.constants.LoginConstants;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UpgradeLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\n\u0010\t¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/update/UpgradeLogger;", "", "", "eventId", "", "", "args", "", "reportDownload", "(I[Ljava/lang/String;)V", "reportInstall", "<init>", "()V", "campus_update_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UpgradeLogger {

    @NotNull
    public static final UpgradeLogger INSTANCE = new UpgradeLogger();

    public final void reportDownload(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(LoginConstants.LOGIN_UPGRADE, Constants.Stage.DOWNLOAD, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportInstall(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info(LoginConstants.LOGIN_UPGRADE, "install", eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }
}
