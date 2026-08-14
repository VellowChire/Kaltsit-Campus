package com.tmall.campus.p1481ad.ubixad.splashad.track;

import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SplashTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\t\u0010\u0007J!\u0010\n\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007J!\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0007J!\u0010\f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\f\u0010\u0007J!\u0010\r\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\r\u0010\u0007J!\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u0007J!\u0010\u000f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0007J!\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0007J!\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0007J3\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/splashad/track/SplashTracker;", "", "", "", "args", "", "operateAdTimeout", "([Ljava/lang/String;)V", "operateAdTotalTimeout", "operateAdApiTime", "operateAdDownloadTime", "touchCutdownTime", "splashToHomeCutdownTime", "reportStackTopName", "showOperateAd", "showProgramAd", "showCampusAdError", "adDisplayEndCallback", "point", "", "eventId", ApiConstants.ApiField.INFO, "(Ljava/lang/String;I[Ljava/lang/String;)V", "module", "Ljava/lang/String;", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSplashTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashTracker.kt\ncom/tmall/campus/ad/ubixad/splashad/track/SplashTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
public final class SplashTracker {

    @NotNull
    public static final SplashTracker INSTANCE = new SplashTracker();

    @Nullable
    public static String module;

    public final void info(String point, int eventId, String... args) {
        String str = module;
        if (str != null) {
            Logger.INSTANCE.info(str, point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
        }
    }

    public final void operateAdTimeout(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("campusAdvertisement", "timeout", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_AVMPINIT_FAILED, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void operateAdTotalTimeout(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("campusAdvertisement", "totalTime", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_INVALID_AVMP_RETURN_TYPE, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void operateAdApiTime(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("campusAdvertisement", "apiTime", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_INVALID_AVMP_PARAM, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void operateAdDownloadTime(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("campusAdvertisement", "downloadTime", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_INVALID_AVMP_CONTEXT, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void touchCutdownTime(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("cutdownTime", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_VM_SYMBOL_NOT_FOUND, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void splashToHomeCutdownTime(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("splashToHomeCutdownTime", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_VM_CALL_FAILED, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void reportStackTopName(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("ubixHotAdvertisement", "stackTopName", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_VM_DESTROIED, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void showOperateAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("campusAdvertisement", "showOperateAd", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_DATA_FILE_MISMATCH_PLATFORM, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void showProgramAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("campusAdvertisement", "showProgramAd", SecExceptionCode.SEC_ERROR_GENERIC_AVMP_INVLIAD_MWUA_DATA_FILE, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void showCampusAdError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.info("campusAdvertisement", "showProgramAd", 1915, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void adDisplayEndCallback(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("adEndCallback", 1918, (String[]) Arrays.copyOf(args, args.length));
    }
}
