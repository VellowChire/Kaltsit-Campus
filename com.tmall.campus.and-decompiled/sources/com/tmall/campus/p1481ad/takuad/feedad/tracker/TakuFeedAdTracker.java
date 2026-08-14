package com.tmall.campus.p1481ad.takuad.feedad.tracker;

import com.ali.user.mobile.rpc.ApiConstants;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TakuFeedAdTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007J!\u0010\n\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007J!\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0007J!\u0010\f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\f\u0010\u0007J3\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/feedad/tracker/TakuFeedAdTracker;", "", "", "", "args", "", "loadAdSuccess", "([Ljava/lang/String;)V", "loadAdFailed", "exposureAdSuccess", "clickAd", "videoAdStart", "videoAdEnd", "point", "", "eventId", ApiConstants.ApiField.INFO, "(Ljava/lang/String;I[Ljava/lang/String;)V", "warn", "<init>", "()V", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuFeedAdTracker {
    public final void info(String point, int eventId, String... args) {
        Logger.INSTANCE.info("takuFeedAdOnlyPic", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void warn(String point, int eventId, String... args) {
        Logger.INSTANCE.warn("takuFeedAdOnlyPic", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info(MUSEvent.ON_LOAD, 3100, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        warn(MUSEvent.ON_LOAD, 3101, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void exposureAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("exposure", 3102, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void clickAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("click", 3103, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdStart(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("video", 3105, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdEnd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("video", 3106, (String[]) Arrays.copyOf(args, args.length));
    }
}
