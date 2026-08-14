package com.tmall.campus.p1481ad.ubixad.incentivead.track;

import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IncentiveAdTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007J!\u0010\n\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007J!\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0007J!\u0010\f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\f\u0010\u0007J!\u0010\r\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\r\u0010\u0007J!\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u0007J!\u0010\u000f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0007J!\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0007J3\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/incentivead/track/IncentiveAdTracker;", "", "", "", "args", "", "loadAdSuccess", "([Ljava/lang/String;)V", "loadAdFailed", "showAdFailed", "showAdSuccess", "clickAd", "closeAd", "adMissionComplete", "videoAdStart", "videoAdComplete", "videoAdSkip", "point", "", "eventId", ApiConstants.ApiField.INFO, "(Ljava/lang/String;I[Ljava/lang/String;)V", "warn", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class IncentiveAdTracker {

    @NotNull
    public static final IncentiveAdTracker INSTANCE = new IncentiveAdTracker();

    public final void info(String point, int eventId, String... args) {
        Logger.INSTANCE.info("IncentiveVideoAd", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void warn(String point, int eventId, String... args) {
        Logger.INSTANCE.warn("IncentiveVideoAd", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info(MUSEvent.ON_LOAD, 2200, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        warn(MUSEvent.ON_LOAD, 2201, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void showAdFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("failed", SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_LOCATION_OBJECT, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void showAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("show", 2202, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void clickAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("click", 2203, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void closeAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("close", 2204, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void adMissionComplete(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("missionComplete", SecExceptionCode.SEC_ERROR_LBSRISK_INPUT_RESET_BINARY_INVALID, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdStart(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("video", SecExceptionCode.SEC_ERROR_LBSRISK_INIT_JNI_FAILED, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdComplete(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("video", SecExceptionCode.SEC_ERROR_LBSRISK_INIT_WUA_FAILED, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdSkip(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("skip", SecExceptionCode.SEC_ERROR_LBSRISK_GET_WUA_FAILED, (String[]) Arrays.copyOf(args, args.length));
    }
}
