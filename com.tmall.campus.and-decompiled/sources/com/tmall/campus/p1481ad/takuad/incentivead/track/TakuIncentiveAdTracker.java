package com.tmall.campus.p1481ad.takuad.incentivead.track;

import com.ali.user.mobile.rpc.ApiConstants;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TakuIncentiveAdTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007J!\u0010\n\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007J!\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0007J!\u0010\f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\f\u0010\u0007J!\u0010\r\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\r\u0010\u0007J!\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u0007J3\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/incentivead/track/TakuIncentiveAdTracker;", "", "", "", "args", "", "loadAdSuccess", "([Ljava/lang/String;)V", "loadAdFailed", "adVideoPlayStart", "adVideoPlayEnd", "adVideoPlayFailed", "adVideoReward", "closeAd", "clickAd", "point", "", "eventId", ApiConstants.ApiField.INFO, "(Ljava/lang/String;I[Ljava/lang/String;)V", "warn", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuIncentiveAdTracker {

    @NotNull
    public static final TakuIncentiveAdTracker INSTANCE = new TakuIncentiveAdTracker();

    public final void info(String point, int eventId, String... args) {
        Logger.INSTANCE.info("TakuIncentiveVideoAd", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void warn(String point, int eventId, String... args) {
        Logger.INSTANCE.warn("TakuIncentiveVideoAd", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info(MUSEvent.ON_LOAD, 3200, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        warn(MUSEvent.ON_LOAD, 3201, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void adVideoPlayStart(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("start", 3202, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void adVideoPlayEnd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("end", 3203, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void adVideoPlayFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("failed", 3204, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void adVideoReward(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("reward", 3205, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void closeAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("close", 3206, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void clickAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("click", 3207, (String[]) Arrays.copyOf(args, args.length));
    }
}
