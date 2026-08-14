package com.tmall.campus.video;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscodeJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/video/TranscodeJob;", "", "inputPath", "", "outputPath", "(Ljava/lang/String;Ljava/lang/String;)V", "getInputPath", "()Ljava/lang/String;", "getOutputPath", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_video_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TranscodeJob {

    @NotNull
    private final String inputPath;

    @NotNull
    private final String outputPath;

    public static /* synthetic */ TranscodeJob copy$default(TranscodeJob transcodeJob, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transcodeJob.inputPath;
        }
        if ((i & 2) != 0) {
            str2 = transcodeJob.outputPath;
        }
        return transcodeJob.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInputPath() {
        return this.inputPath;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutputPath() {
        return this.outputPath;
    }

    @NotNull
    public final TranscodeJob copy(@NotNull String inputPath, @NotNull String outputPath) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        return new TranscodeJob(inputPath, outputPath);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscodeJob)) {
            return false;
        }
        TranscodeJob transcodeJob = (TranscodeJob) other;
        return Intrinsics.areEqual(this.inputPath, transcodeJob.inputPath) && Intrinsics.areEqual(this.outputPath, transcodeJob.outputPath);
    }

    public int hashCode() {
        return (this.inputPath.hashCode() * 31) + this.outputPath.hashCode();
    }

    @NotNull
    public String toString() {
        return "TranscodeJob(inputPath=" + this.inputPath + ", outputPath=" + this.outputPath + DinamicTokenizer.TokenRPR;
    }

    public TranscodeJob(@NotNull String inputPath, @NotNull String outputPath) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        this.inputPath = inputPath;
        this.outputPath = outputPath;
    }

    @NotNull
    public final String getInputPath() {
        return this.inputPath;
    }

    @NotNull
    public final String getOutputPath() {
        return this.outputPath;
    }
}
