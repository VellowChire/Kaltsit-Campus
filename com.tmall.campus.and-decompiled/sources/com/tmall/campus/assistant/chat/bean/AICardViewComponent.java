package com.tmall.campus.assistant.chat.bean;

import androidx.annotation.Keep;
import androidx.lifecycle.MutableLiveData;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.session.bean.AICardDataComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AICardViewComponent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0006\u0010 \u001a\u00020\tJ\u0006\u0010!\u001a\u00020\tJ\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000e\u0010\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/AICardViewComponent;", "", "text", "", "cardInfo", "Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "streaming", "Landroidx/lifecycle/MutableLiveData;", "isStreaming", "", "(Ljava/lang/String;Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;Landroidx/lifecycle/MutableLiveData;Z)V", "getCardInfo", "()Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "()Z", "setStreaming", "(Z)V", "getStreaming", "()Landroidx/lifecycle/MutableLiveData;", "(Landroidx/lifecycle/MutableLiveData;)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "isCard", "isText", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AICardViewComponent {

    @Nullable
    private final AICardDataComponent cardInfo;
    private boolean isStreaming;

    @NotNull
    private MutableLiveData<String> streaming;

    @Nullable
    private String text;

    public AICardViewComponent() {
        this(null, null, null, false, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AICardViewComponent copy$default(AICardViewComponent aICardViewComponent, String str, AICardDataComponent aICardDataComponent, MutableLiveData mutableLiveData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aICardViewComponent.text;
        }
        if ((i & 2) != 0) {
            aICardDataComponent = aICardViewComponent.cardInfo;
        }
        if ((i & 4) != 0) {
            mutableLiveData = aICardViewComponent.streaming;
        }
        if ((i & 8) != 0) {
            z = aICardViewComponent.isStreaming;
        }
        return aICardViewComponent.copy(str, aICardDataComponent, mutableLiveData, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AICardDataComponent getCardInfo() {
        return this.cardInfo;
    }

    @NotNull
    public final MutableLiveData<String> component3() {
        return this.streaming;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsStreaming() {
        return this.isStreaming;
    }

    @NotNull
    public final AICardViewComponent copy(@Nullable String text, @Nullable AICardDataComponent cardInfo, @NotNull MutableLiveData<String> streaming, boolean isStreaming) {
        Intrinsics.checkNotNullParameter(streaming, "streaming");
        return new AICardViewComponent(text, cardInfo, streaming, isStreaming);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AICardViewComponent)) {
            return false;
        }
        AICardViewComponent aICardViewComponent = (AICardViewComponent) other;
        return Intrinsics.areEqual(this.text, aICardViewComponent.text) && Intrinsics.areEqual(this.cardInfo, aICardViewComponent.cardInfo) && Intrinsics.areEqual(this.streaming, aICardViewComponent.streaming) && this.isStreaming == aICardViewComponent.isStreaming;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AICardDataComponent aICardDataComponent = this.cardInfo;
        return ((((iHashCode + (aICardDataComponent != null ? aICardDataComponent.hashCode() : 0)) * 31) + this.streaming.hashCode()) * 31) + Boolean.hashCode(this.isStreaming);
    }

    @NotNull
    public String toString() {
        return "AICardViewComponent(text=" + this.text + ", cardInfo=" + this.cardInfo + ", streaming=" + this.streaming + ", isStreaming=" + this.isStreaming + DinamicTokenizer.TokenRPR;
    }

    public AICardViewComponent(@Nullable String str, @Nullable AICardDataComponent aICardDataComponent, @NotNull MutableLiveData<String> streaming, boolean z) {
        Intrinsics.checkNotNullParameter(streaming, "streaming");
        this.text = str;
        this.cardInfo = aICardDataComponent;
        this.streaming = streaming;
        this.isStreaming = z;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    @Nullable
    public final AICardDataComponent getCardInfo() {
        return this.cardInfo;
    }

    public /* synthetic */ AICardViewComponent(String str, AICardDataComponent aICardDataComponent, MutableLiveData mutableLiveData, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : aICardDataComponent, (i & 4) != 0 ? new MutableLiveData() : mutableLiveData, (i & 8) != 0 ? false : z);
    }

    @NotNull
    public final MutableLiveData<String> getStreaming() {
        return this.streaming;
    }

    public final void setStreaming(@NotNull MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.streaming = mutableLiveData;
    }

    public final boolean isStreaming() {
        return this.isStreaming;
    }

    public final void setStreaming(boolean z) {
        this.isStreaming = z;
    }

    public final boolean isText() {
        String str = this.text;
        return (str == null || str.length() == 0 || this.cardInfo != null) ? false : true;
    }

    public final boolean isCard() {
        String str = this.text;
        return (str == null || str.length() == 0) && this.cardInfo != null;
    }
}
