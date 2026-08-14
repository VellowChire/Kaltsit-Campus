package com.tmall.campus.receiveshare;

import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrintTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/PrintTracker;", "", "", "eventId", "", "", "args", "", "track", "(I[Ljava/lang/String;)V", "<init>", "()V", "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PrintTracker {

    @NotNull
    public static final PrintTracker INSTANCE = new PrintTracker();

    public final void track(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("Print", "failed", eventId, false, (String[]) Arrays.copyOf(args, args.length));
    }
}
