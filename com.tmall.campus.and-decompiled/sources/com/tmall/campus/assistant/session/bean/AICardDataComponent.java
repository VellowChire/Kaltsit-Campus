package com.tmall.campus.assistant.session.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatStreamResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "", "itemType", "", "itemData", "(Ljava/lang/String;Ljava/lang/String;)V", "getItemData", "()Ljava/lang/String;", "getItemType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AICardDataComponent {

    @Nullable
    private final String itemData;

    @Nullable
    private final String itemType;

    public static /* synthetic */ AICardDataComponent copy$default(AICardDataComponent aICardDataComponent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aICardDataComponent.itemType;
        }
        if ((i & 2) != 0) {
            str2 = aICardDataComponent.itemData;
        }
        return aICardDataComponent.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemData() {
        return this.itemData;
    }

    @NotNull
    public final AICardDataComponent copy(@Nullable String itemType, @Nullable String itemData) {
        return new AICardDataComponent(itemType, itemData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AICardDataComponent)) {
            return false;
        }
        AICardDataComponent aICardDataComponent = (AICardDataComponent) other;
        return Intrinsics.areEqual(this.itemType, aICardDataComponent.itemType) && Intrinsics.areEqual(this.itemData, aICardDataComponent.itemData);
    }

    public int hashCode() {
        String str = this.itemType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AICardDataComponent(itemType=" + this.itemType + ", itemData=" + this.itemData + DinamicTokenizer.TokenRPR;
    }

    public AICardDataComponent(@Nullable String str, @Nullable String str2) {
        this.itemType = str;
        this.itemData = str2;
    }

    @Nullable
    public final String getItemType() {
        return this.itemType;
    }

    @Nullable
    public final String getItemData() {
        return this.itemData;
    }
}
