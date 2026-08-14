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
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/Choice;", "", "finishReason", "", "message", "Lcom/tmall/campus/messager/photosolve/bean/Message;", "(Ljava/lang/String;Lcom/tmall/campus/messager/photosolve/bean/Message;)V", "getFinishReason", "()Ljava/lang/String;", "getMessage", "()Lcom/tmall/campus/messager/photosolve/bean/Message;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class Choice {

    @Nullable
    private final String finishReason;

    @Nullable
    private final Message message;

    public static /* synthetic */ Choice copy$default(Choice choice, String str, Message message, int i, Object obj) {
        if ((i & 1) != 0) {
            str = choice.finishReason;
        }
        if ((i & 2) != 0) {
            message = choice.message;
        }
        return choice.copy(str, message);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFinishReason() {
        return this.finishReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Message getMessage() {
        return this.message;
    }

    @NotNull
    public final Choice copy(@Nullable String finishReason, @Nullable Message message) {
        return new Choice(finishReason, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Choice)) {
            return false;
        }
        Choice choice = (Choice) other;
        return Intrinsics.areEqual(this.finishReason, choice.finishReason) && Intrinsics.areEqual(this.message, choice.message);
    }

    public int hashCode() {
        String str = this.finishReason;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Message message = this.message;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Choice(finishReason=" + this.finishReason + ", message=" + this.message + DinamicTokenizer.TokenRPR;
    }

    public Choice(@Nullable String str, @Nullable Message message) {
        this.finishReason = str;
        this.message = message;
    }

    @Nullable
    public final String getFinishReason() {
        return this.finishReason;
    }

    @Nullable
    public final Message getMessage() {
        return this.message;
    }
}
