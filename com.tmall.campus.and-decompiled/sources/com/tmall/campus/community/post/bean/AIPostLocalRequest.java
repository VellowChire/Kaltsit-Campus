package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPostLocalRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/AIPostLocalRequest;", "Lcom/tmall/campus/community/post/bean/PostRequest;", "aiPostRequest", "Lcom/tmall/campus/community/post/bean/AIPostRequest;", "(Lcom/tmall/campus/community/post/bean/AIPostRequest;)V", "getAiPostRequest", "()Lcom/tmall/campus/community/post/bean/AIPostRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIPostLocalRequest extends PostRequest {

    @NotNull
    private final AIPostRequest aiPostRequest;

    public static /* synthetic */ AIPostLocalRequest copy$default(AIPostLocalRequest aIPostLocalRequest, AIPostRequest aIPostRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            aIPostRequest = aIPostLocalRequest.aiPostRequest;
        }
        return aIPostLocalRequest.copy(aIPostRequest);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AIPostRequest getAiPostRequest() {
        return this.aiPostRequest;
    }

    @NotNull
    public final AIPostLocalRequest copy(@NotNull AIPostRequest aiPostRequest) {
        Intrinsics.checkNotNullParameter(aiPostRequest, "aiPostRequest");
        return new AIPostLocalRequest(aiPostRequest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AIPostLocalRequest) && Intrinsics.areEqual(this.aiPostRequest, ((AIPostLocalRequest) other).aiPostRequest);
    }

    public int hashCode() {
        return this.aiPostRequest.hashCode();
    }

    @NotNull
    public String toString() {
        return "AIPostLocalRequest(aiPostRequest=" + this.aiPostRequest + DinamicTokenizer.TokenRPR;
    }

    @NotNull
    public final AIPostRequest getAiPostRequest() {
        return this.aiPostRequest;
    }

    public AIPostLocalRequest(@NotNull AIPostRequest aiPostRequest) {
        Intrinsics.checkNotNullParameter(aiPostRequest, "aiPostRequest");
        this.aiPostRequest = aiPostRequest;
    }
}
