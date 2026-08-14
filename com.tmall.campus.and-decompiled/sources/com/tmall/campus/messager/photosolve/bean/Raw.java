package com.tmall.campus.messager.photosolve.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveStreamResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/Raw;", "", "output", "Lcom/tmall/campus/messager/photosolve/bean/Output;", SignConstants.MIDDLE_PARAM_REQUEST_ID, "", "usage", "Lcom/tmall/campus/messager/photosolve/bean/Usage;", "(Lcom/tmall/campus/messager/photosolve/bean/Output;Ljava/lang/String;Lcom/tmall/campus/messager/photosolve/bean/Usage;)V", "getOutput", "()Lcom/tmall/campus/messager/photosolve/bean/Output;", "getRequestId", "()Ljava/lang/String;", "getUsage", "()Lcom/tmall/campus/messager/photosolve/bean/Usage;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class Raw {

    @Nullable
    private final Output output;

    @Nullable
    private final String requestId;

    @Nullable
    private final Usage usage;

    public static /* synthetic */ Raw copy$default(Raw raw, Output output, String str, Usage usage, int i, Object obj) {
        if ((i & 1) != 0) {
            output = raw.output;
        }
        if ((i & 2) != 0) {
            str = raw.requestId;
        }
        if ((i & 4) != 0) {
            usage = raw.usage;
        }
        return raw.copy(output, str, usage);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Output getOutput() {
        return this.output;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Usage getUsage() {
        return this.usage;
    }

    @NotNull
    public final Raw copy(@Nullable Output output, @Nullable String requestId, @Nullable Usage usage) {
        return new Raw(output, requestId, usage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Raw)) {
            return false;
        }
        Raw raw = (Raw) other;
        return Intrinsics.areEqual(this.output, raw.output) && Intrinsics.areEqual(this.requestId, raw.requestId) && Intrinsics.areEqual(this.usage, raw.usage);
    }

    public int hashCode() {
        Output output = this.output;
        int iHashCode = (output == null ? 0 : output.hashCode()) * 31;
        String str = this.requestId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Usage usage = this.usage;
        return iHashCode2 + (usage != null ? usage.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Raw(output=" + this.output + ", requestId=" + this.requestId + ", usage=" + this.usage + DinamicTokenizer.TokenRPR;
    }

    public Raw(@Nullable Output output, @Nullable String str, @Nullable Usage usage) {
        this.output = output;
        this.requestId = str;
        this.usage = usage;
    }

    @Nullable
    public final Output getOutput() {
        return this.output;
    }

    @Nullable
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final Usage getUsage() {
        return this.usage;
    }
}
