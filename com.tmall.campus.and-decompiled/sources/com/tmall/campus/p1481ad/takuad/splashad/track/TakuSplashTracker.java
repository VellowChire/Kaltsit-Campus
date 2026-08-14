package com.tmall.campus.p1481ad.takuad.splashad.track;

import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakuSplashTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\r\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u000e\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u000f\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u0010\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u0011\u0010\u000bJ3\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/splashad/track/TakuSplashTracker;", "", "", "isHotStart", "", "setTrackerModule", "(Z)V", "", "", "args", "loadAdSuccess", "([Ljava/lang/String;)V", "loadAdFailed", "showAdSuccess", "showAdFailed", "closeAd", "skipAd", "clickAd", "point", "", "eventId", ApiConstants.ApiField.INFO, "(Ljava/lang/String;I[Ljava/lang/String;)V", "warn", "module", "Ljava/lang/String;", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTakuSplashTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakuSplashTracker.kt\ncom/tmall/campus/ad/takuad/splashad/track/TakuSplashTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public final class TakuSplashTracker {

    @NotNull
    public static final TakuSplashTracker INSTANCE = new TakuSplashTracker();

    @Nullable
    public static String module;

    public final void setTrackerModule(boolean isHotStart) {
        module = !isHotStart ? "takuAdvertisement" : "takuHotAdvertisement";
    }

    public final void info(String point, int eventId, String... args) {
        String str = module;
        if (str != null) {
            Logger.INSTANCE.info(str, point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
        }
    }

    public final void warn(String point, int eventId, String... args) {
        String str = module;
        if (str != null) {
            Logger.INSTANCE.warn(str, point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
        }
    }

    public final void loadAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info(MUSEvent.ON_LOAD, SecExceptionCode.SEC_ERROR_UT_ANDROID, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        warn(MUSEvent.ON_LOAD, SecExceptionCode.SEC_ERROR_UT_ANDROID_INVALID_PARA, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void showAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("show", 2902, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void showAdFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        warn("show", 2903, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void closeAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("close", 2904, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void skipAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("skip", 2905, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void clickAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("click", 2906, (String[]) Arrays.copyOf(args, args.length));
    }
}
