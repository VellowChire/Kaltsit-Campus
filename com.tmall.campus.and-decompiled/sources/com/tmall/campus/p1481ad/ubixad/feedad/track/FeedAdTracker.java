package com.tmall.campus.p1481ad.ubixad.feedad.track;

import com.ali.user.mobile.rpc.ApiConstants;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.enums.AdProgramType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FeedAdTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ\u001f\u0010\f\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ1\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ\u001f\u0010\u0013\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ\u001f\u0010\u0014\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ\u001f\u0010\u0015\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ\u001f\u0010\u0016\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003¢\u0006\u0002\u0010\nJ1\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0011R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/feedad/track/FeedAdTracker;", "", "type", "", "(Ljava/lang/String;)V", "module", "clickAd", "", "args", "", "([Ljava/lang/String;)V", "closeAd", "exposureAdSuccess", ApiConstants.ApiField.INFO, "point", "eventId", "", "(Ljava/lang/String;I[Ljava/lang/String;)V", "loadAdFailed", "loadAdSuccess", "videoAdEnd", "videoAdError", "videoAdStart", "warn", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFeedAdTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedAdTracker.kt\ncom/tmall/campus/ad/ubixad/feedad/track/FeedAdTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public final class FeedAdTracker {

    @Nullable
    public String module;

    public FeedAdTracker(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.module = Intrinsics.areEqual(type, AdProgramType.INLIST.getType()) ? "feedAdPicAndVideo" : "feedAdOnlyPic";
    }

    public final void info(String point, int eventId, String... args) {
        String str = this.module;
        if (str != null) {
            Logger.INSTANCE.info(str, point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
        }
    }

    public final void warn(String point, int eventId, String... args) {
        String str = this.module;
        if (str != null) {
            Logger.INSTANCE.warn(str, point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
        }
    }

    public final void loadAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info(MUSEvent.ON_LOAD, 2100, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void loadAdFailed(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        warn(MUSEvent.ON_LOAD, 2101, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void exposureAdSuccess(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("exposure", 2102, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void clickAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("click", 2103, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void closeAd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("close", 2104, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdStart(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("video", 2105, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdEnd(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("video", 2106, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void videoAdError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("video", 2107, (String[]) Arrays.copyOf(args, args.length));
    }
}
