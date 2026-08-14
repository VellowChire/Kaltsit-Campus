package com.tmall.campus.video;

import com.ali.user.mobile.app.constant.UTConstant;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VideoInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/video/VideoInfo;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", MediaFormat.KEY_BIT_RATE, "Ljava/lang/String;", "getBitrate", "format", "getFormat", "", "width", "J", "getWidth", "()J", "height", "getHeight", "", "duration", "Ljava/lang/Float;", "getDuration", "()Ljava/lang/Float;", "frameRate", UTConstant.Args.UT_SUCCESS_F, "getFrameRate", "()F", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Float;F)V", "campus_video_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class VideoInfo {

    @NotNull
    public final String bitrate;

    @Nullable
    public final Float duration;

    @NotNull
    public final String format;
    public final float frameRate;
    public final long height;
    public final long width;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoInfo)) {
            return false;
        }
        VideoInfo videoInfo = (VideoInfo) other;
        return Intrinsics.areEqual(this.bitrate, videoInfo.bitrate) && Intrinsics.areEqual(this.format, videoInfo.format) && this.width == videoInfo.width && this.height == videoInfo.height && Intrinsics.areEqual((Object) this.duration, (Object) videoInfo.duration) && Float.compare(this.frameRate, videoInfo.frameRate) == 0;
    }

    public int hashCode() {
        int iHashCode = ((((((this.bitrate.hashCode() * 31) + this.format.hashCode()) * 31) + Long.hashCode(this.width)) * 31) + Long.hashCode(this.height)) * 31;
        Float f = this.duration;
        return ((iHashCode + (f == null ? 0 : f.hashCode())) * 31) + Float.hashCode(this.frameRate);
    }

    @NotNull
    public String toString() {
        return "VideoInfo(bitrate=" + this.bitrate + ", format=" + this.format + ", width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + ", frameRate=" + this.frameRate + DinamicTokenizer.TokenRPR;
    }

    public VideoInfo(@NotNull String bitrate, @NotNull String format, long j, long j2, @Nullable Float f, float f2) {
        Intrinsics.checkNotNullParameter(bitrate, "bitrate");
        Intrinsics.checkNotNullParameter(format, "format");
        this.bitrate = bitrate;
        this.format = format;
        this.width = j;
        this.height = j2;
        this.duration = f;
        this.frameRate = f2;
    }

    @NotNull
    public final String getBitrate() {
        return this.bitrate;
    }

    @NotNull
    public final String getFormat() {
        return this.format;
    }

    public final long getWidth() {
        return this.width;
    }

    public final long getHeight() {
        return this.height;
    }

    @Nullable
    public final Float getDuration() {
        return this.duration;
    }

    public final float getFrameRate() {
        return this.frameRate;
    }
}
