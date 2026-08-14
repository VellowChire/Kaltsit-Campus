package com.tmall.campus.messager.photosolve.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveStreamResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/Usage;", "", "imageTokens", "", "inputTokens", "outputTokens", "totalTokens", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImageTokens", "()Ljava/lang/String;", "getInputTokens", "getOutputTokens", "getTotalTokens", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class Usage {

    @Nullable
    private final String imageTokens;

    @Nullable
    private final String inputTokens;

    @Nullable
    private final String outputTokens;

    @Nullable
    private final String totalTokens;

    public static /* synthetic */ Usage copy$default(Usage usage, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = usage.imageTokens;
        }
        if ((i & 2) != 0) {
            str2 = usage.inputTokens;
        }
        if ((i & 4) != 0) {
            str3 = usage.outputTokens;
        }
        if ((i & 8) != 0) {
            str4 = usage.totalTokens;
        }
        return usage.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageTokens() {
        return this.imageTokens;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInputTokens() {
        return this.inputTokens;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOutputTokens() {
        return this.outputTokens;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalTokens() {
        return this.totalTokens;
    }

    @NotNull
    public final Usage copy(@Nullable String imageTokens, @Nullable String inputTokens, @Nullable String outputTokens, @Nullable String totalTokens) {
        return new Usage(imageTokens, inputTokens, outputTokens, totalTokens);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Usage)) {
            return false;
        }
        Usage usage = (Usage) other;
        return Intrinsics.areEqual(this.imageTokens, usage.imageTokens) && Intrinsics.areEqual(this.inputTokens, usage.inputTokens) && Intrinsics.areEqual(this.outputTokens, usage.outputTokens) && Intrinsics.areEqual(this.totalTokens, usage.totalTokens);
    }

    public int hashCode() {
        String str = this.imageTokens;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.inputTokens;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.outputTokens;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.totalTokens;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Usage(imageTokens=" + this.imageTokens + ", inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", totalTokens=" + this.totalTokens + DinamicTokenizer.TokenRPR;
    }

    public Usage(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.imageTokens = str;
        this.inputTokens = str2;
        this.outputTokens = str3;
        this.totalTokens = str4;
    }

    @Nullable
    public final String getImageTokens() {
        return this.imageTokens;
    }

    @Nullable
    public final String getInputTokens() {
        return this.inputTokens;
    }

    @Nullable
    public final String getOutputTokens() {
        return this.outputTokens;
    }

    @Nullable
    public final String getTotalTokens() {
        return this.totalTokens;
    }
}
