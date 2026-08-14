package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomPromptResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/CustomPromptItem;", "", "name", "", "result", "truncated", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "getResult", "getTruncated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/ainote/bean/CustomPromptItem;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CustomPromptItem {

    @NotNull
    public static final String MIND_NOTE = "mind-note";

    @NotNull
    public static final String TEXT_SUMMARY = "text-summary";

    @NotNull
    public static final String TITLE_SUMMARY = "title-summary";

    @Nullable
    private final String name;

    @Nullable
    private final String result;

    @Nullable
    private final Boolean truncated;

    public static /* synthetic */ CustomPromptItem copy$default(CustomPromptItem customPromptItem, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customPromptItem.name;
        }
        if ((i & 2) != 0) {
            str2 = customPromptItem.result;
        }
        if ((i & 4) != 0) {
            bool = customPromptItem.truncated;
        }
        return customPromptItem.copy(str, str2, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getTruncated() {
        return this.truncated;
    }

    @NotNull
    public final CustomPromptItem copy(@JSONField(name = "Name") @Nullable String name, @JSONField(name = "Result") @Nullable String result, @JSONField(name = "Truncated") @Nullable Boolean truncated) {
        return new CustomPromptItem(name, result, truncated);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomPromptItem)) {
            return false;
        }
        CustomPromptItem customPromptItem = (CustomPromptItem) other;
        return Intrinsics.areEqual(this.name, customPromptItem.name) && Intrinsics.areEqual(this.result, customPromptItem.result) && Intrinsics.areEqual(this.truncated, customPromptItem.truncated);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.result;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.truncated;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomPromptItem(name=" + this.name + ", result=" + this.result + ", truncated=" + this.truncated + DinamicTokenizer.TokenRPR;
    }

    public CustomPromptItem(@JSONField(name = "Name") @Nullable String str, @JSONField(name = "Result") @Nullable String str2, @JSONField(name = "Truncated") @Nullable Boolean bool) {
        this.name = str;
        this.result = str2;
        this.truncated = bool;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getResult() {
        return this.result;
    }

    @Nullable
    public final Boolean getTruncated() {
        return this.truncated;
    }
}
